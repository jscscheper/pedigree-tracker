package nl.bioinf.pedigreetracker.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.IOException;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.fasterxml.jackson.databind.ObjectMapper;

/**
 *  The CalculateProbabilities class uses the pedigree data fetched from the PedigreesServlet and calculates the
 *  probability offspring will contract a hereditary disease.
 *
 * @author Martijn van der Werff & Dennis Scheper
 * @version 1.0
 * @since 2021-02-03
 */

public class CalculateProbabilities {

    /**
     * This method is the engine of the program. It uses methods created later to converts the JSON String from the
     * PedigreeServlet into the right data formats which can be used to do the probability calculations.
     *
     * @param jsonData The String from the PedigreeServlet
     * @return String JSON data as String to update the pedigree
     */
    public String start(String jsonData) {
        CalculateProbabilities pedigreeGenerator = new CalculateProbabilities();
        ArrayList<String> formatForDiseaseFinder =  pedigreeGenerator.createPedigree(jsonData);
        ArrayList<String> diseaseNodes = pedigreeGenerator.findCalcNodes(formatForDiseaseFinder);
        List<Map<String, String>> diseasesChecked = checkDiseaseType(diseaseNodes);
        return probChilds(diseasesChecked, formatForDiseaseFinder);
    }

    /**
     * Method creating an ArrayList of Strings which is used for further processing.
     * @param jsonString JSON string form the PedigreeServlet
     * @return the ArrayList of JSON Strings
     */
    private ArrayList<String> createPedigree(String jsonString) {
        ArrayList<String> array = new ArrayList<>();
        JSONObject data = new JSONObject(jsonString);
        JSONArray jsonArray = data.getJSONArray("data");

        for(int i=0; i<jsonArray.length(); i++) {
            String jsonObject = jsonArray.getJSONObject(i).toString();
            array.add(jsonObject);
        }
        return array;
    }

    /**
     * This method uses a pattern to find the JSON Strings which contain a disease. These are used later to calculate
     * the probabilities.
     * @param jsonStrings ArrayList of strings
     * @return an ArrayList of the Strings which contain a disease.
     */
    private ArrayList<String> findCalcNodes(ArrayList<String> jsonStrings) {
        Pattern diseasePattern = Pattern.compile("diagnosis_age");
        ArrayList<String> nodesWithDisease = new ArrayList<>();
        for (String s : jsonStrings) {
            Matcher matchDisease = diseasePattern.matcher(s);
            if (matchDisease.find()) {
                nodesWithDisease.add(s);
            }
        }
        return nodesWithDisease;
    }

    /**
     * Because the model works with dominant and recessive diseases, this method checks if the disease which is added
     * by the user is dominant or recessive. This is done because both types have different probability values. After
     * this check is done the amount of diseases are measured and using the amount the probabilities are carefully
     * calculated. At last these probabilities are added to the map.
     * @param diseaseNodes the Strings which contain a disease
     * @return Maps stored in an ArrayList containing the calculated probabilities per person
     */
    private List<Map<String, String>> checkDiseaseType(ArrayList<String> diseaseNodes) {

        String[] acceptedDiseasesListRec = {
                "Cystic fibrosis", "Sickle-cell disease", "Tay-Sachs disease", "Oculocutaneous Albinism",
                "Alkaptonuria", "Bartter", "Galactosaemia", "Wilson's disease", "Phenylketonuria",
                "Glycogen storage disease", "Gaucher disease", "Canavan disease",
                "Neutropenia", "Ellis-van Creveld syndrome", "Niemann-Pick disease", "Robert's syndrome"};

        String[] acceptedDiseasesListDominant = {"Huntington disease", "Neurofibromatosis type 1",
                "Neurofibromatosis type 2", "Marfan syndrome", "Hereditary nonpolyposis colorectal cancer",
                "Hereditary multiple exostoses", "Exostoses", "Tuberous sclerosis", "Von Willebrand disease",
                "Acute intermittent porphyria"};
        List<Map<String, String>> listOfMaps =
                new ArrayList<>();
        // Builds a map for each node (as String) in the Arraylist
        for (String jsonString : diseaseNodes) {
            try {
                ObjectMapper mapper = new ObjectMapper();
                // convert JSON string to Map
                Map<String, String> map = mapper.readValue(jsonString, Map.class);
                listOfMaps.add(map);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        // Creates iterator object
        Iterator<Map<String, String>> iterator =
                listOfMaps.iterator();

        // Loops through the list op maps, in which each map is a node
        while (iterator.hasNext()) {
            int dominantDisease = 0;
            int recessiveDisease = 0;
            Map<String, String> node = iterator.next();
            // Loops all keys per node and replaces the "_" for " "
            for (String key : node.keySet()) {
                key = key.replaceAll("_", " ");
                // Checks if the key contains one of the diseases in the dominant list
                for (String s : acceptedDiseasesListDominant) {
                    if (key.contains(s)) {
                        dominantDisease++;
                    }
                }
                // Checks if the key contains one of the diseases in the recessive list
                for (String s : acceptedDiseasesListRec) {
                    if (key.contains(s)) {
                        recessiveDisease++;
                    }
                }
            }
            node.put("Dominant", String.valueOf(dominantDisease));
            node.put("Recessive", String.valueOf(recessiveDisease));
        }

        // Counts the amount if dominant and recessive diseases per node and calculates the probability
        for (Map<String, String> map : listOfMaps) {
            int amountDominantDiseases = Integer.parseInt(map.get("Dominant"));
            int amountRecessiveDiseases = Integer.parseInt(map.get("Recessive"));
            float totalProb = (float) (Math.pow(0.8125, amountDominantDiseases) *
                    Math.pow(0.33, amountRecessiveDiseases) * 100);
            // Probability added to the node
            map.put("probability", String.valueOf(totalProb));
            map.remove("Dominant");
            map.remove("Recessive");
        }
        return listOfMaps;
    }

    /**
     * This last method uses a nested HashMap to keep track of the parents of children and if the are carrying a
     * disease. If they carry a disease the parents their ID's (inner map) are linked to the to the child (outer map).
     * After this is done, the Maps are transformed to JSON objects and these JSON objects are turned into Strings.
     * @param probParents The calculated probabilities which must be added to the JSON data
     * @param nodes The persons (nodes) that are present in the pedigree
     * @return String of JSON object which is send back to the user and updates the pedigree
     */
    private String probChilds(List<Map<String, String>> probParents, ArrayList<String> nodes) {
        List<Map<String, String>> nodesToMap =
                new ArrayList<>();
        // Each node transformed to a map
        for (String jsonString : nodes) {
            try {
                ObjectMapper mapper = new ObjectMapper();
                // convert JSON string to Map
                Map<String, String> map = mapper.readValue(jsonString, Map.class);
                nodesToMap.add(map);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        // Iterator object to loop through the the parent maps with probabilities and id's
        Iterator<Map<String, String>> iteratorParents = probParents.iterator();

        // Inner and outer map for link the child id's to the id's and probabilities of the parents
        HashMap<String, HashMap<String, String>> outerMap = new HashMap<String, HashMap<String, String>>();
        HashMap<String, String> innerMap1 = new HashMap<String, String>();
        ArrayList<String> innerKeys = new ArrayList<>();

        // Adds the id and probability of a parent te the inner map
        while (iteratorParents.hasNext()) {
            Map<String, String> parent = iteratorParents.next();
            innerMap1.put(parent.get("name"), parent.get("probability"));
            innerKeys.add(parent.get("name"));
        }

        Iterator<Map<String, String>> iteratorNodes =
                nodesToMap.iterator();
        double probs = 0;
        // Adds the probability value to each key
        for (String key : innerMap1.keySet()) {

            probs += Double.parseDouble(innerMap1.get(key));
        }
        ArrayList<String> outerKeys = new ArrayList<>();
        /*
         If node values of father and mother are in the map with the parent id's and probabilities then the key
         of the child is added to the outer map like this: {child1={mother1=1.0, father1=-.0}}. This keeps track
         of the carrying parents per child.
         */
        while (iteratorNodes.hasNext()) {
            Map<String, String> node = iteratorNodes.next();
            if (innerMap1.containsKey(node.get("father")) || innerMap1.containsKey(node.get("mother"))) {
                outerMap.put(node.get("name"), innerMap1);
                outerKeys.add(node.get("name"));
                node.put("probability", String.valueOf(probs));
            }
            // When key "noparents" is present the child can't have a probability
            if (node.containsKey("noparents")) {
                node.remove("probability");
            }

            // When a child is sick the probability is removed because it is no longer needed
            Set<String> nodeKeys = node.keySet();
            for (String key : nodeKeys) {
                if (key.contains("diagnosis_age") && outerKeys.contains(node.get("name"))) {
                    for (String keyOuter : outerKeys) {
                        if (keyOuter.equals(node.get("name")))
                            outerMap.remove(keyOuter);
                    }
                }
            }
        }
        for (String key : innerKeys) {
            if (outerKeys.contains(key)) {
                innerMap1.remove(key);
            }
        }

        // Adds the probability to the nodes when they are present in outer map as key
        for (var Entry : outerMap.entrySet()) {
            for (var nameEntry : Entry.getValue().entrySet()) {
                String nodeId = nameEntry.getKey();
                String nodeProb = nameEntry.getValue();
                for (Map<String, String> finalNodes : nodesToMap) {
                    if (finalNodes.containsKey(nodeId)) {
                        finalNodes.put("probability", nodeProb);
                    }
                }
            }
        }

        // Maps transformed to JSON objects string which are used to store the data.
        ObjectMapper mapper = new ObjectMapper();
        ArrayList<String> jsonPedigreeInput = new ArrayList<>();
        for (Map<String, String> map : nodesToMap) {
            try {
                // convert map to JSON string
                String json = mapper.writeValueAsString(map);
                jsonPedigreeInput.add(json);
            } catch (JsonProcessingException e) {
                e.printStackTrace();
            }
        }

        return jsonPedigreeInput.toString();
    }
}
