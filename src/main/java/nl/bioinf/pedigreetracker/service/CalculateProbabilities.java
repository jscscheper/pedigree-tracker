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
    public ArrayList<String> createPedigree(String jsonString) {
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

    public ArrayList<String> findCalcNodes(ArrayList<String> jsonStrings) {

        Pattern diseasePattern = Pattern.compile("diagnosis_age");
        ArrayList<String> nodesWithDisease = new ArrayList<>();
        for (String s : jsonStrings) {
            Matcher matchDisease = diseasePattern.matcher(s);
            if (matchDisease.find()) {
                nodesWithDisease.add(s);
            }
        }
        //System.out.println(nodesWithDisease);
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
    public List<Map<String, String>> checkDiseaseType(ArrayList<String> diseaseNodes) {

        String[] acceptedDiseasesListRec = {
                "Cystic fibrosis", "Sickle-cell disease", "Tay-Sachs disease", "Oculocutaneous Albinism",
                "Alkaptonuria", "Bartter", "Galactosaemia", "Wilson's disease", "Phenylketonuria",
                "Glycogen storage disease", "Gaucher disease", "Canavan disease",
                "Neutropenia", "Ellis-van Creveld syndrome", "Niemann-Pick disease", "Robert's syndrome"};

        String[] acceptedDiseasesListDominant = {"Huntington's disease", "Neurofibromatosis type 1",
                "Neurofibromatosis type 2", "Marfan syndrome", "Hereditary nonpolyposis colorectal cancer",
                "Hereditary multiple exostoses", "Exostoses", "Tuberous sclerosis", "Von Willebrand disease",
                "Acute intermittent porphyria"};
        List<Map<String, String>> listOfMaps =
                new ArrayList<>();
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
        Iterator<Map<String, String>> iterator =
                listOfMaps.iterator();
        while (iterator.hasNext()) {
            int dominantDisease = 0;
            int recessiveDisease = 0;
            Map<String, String> node = iterator.next();
            for (String key : node.keySet()) {
                key = key.replaceAll("_", " ");
                for (String s : acceptedDiseasesListDominant) {
                    if (key.contains(s)) {
                        dominantDisease++;
                    }
                }
                for (String s : acceptedDiseasesListRec) {
                    if (key.contains(s)) {
                        recessiveDisease++;
                    }
                }
            }
            node.put("Dominant", String.valueOf(dominantDisease));
            node.put("Recessive", String.valueOf(recessiveDisease));
        }

        for (Map<String, String> map : listOfMaps) {
            int amountDominantDiseases = Integer.parseInt(map.get("Dominant"));
            int amountRecessiveDiseases = Integer.parseInt(map.get("Recessive"));
            float totalProb = (float) (0.8125 * (float)amountDominantDiseases *
                    (0.33 * (float)amountRecessiveDiseases) * 100);
            if (totalProb > 100) {
                totalProb = 100;
            }
            map.put("probability", String.valueOf(totalProb));
            map.remove("Dominant");
            map.remove("Recessive");
        }
        return listOfMaps;
    }

    /**
     * This laste method uses a nested HashMap to keep track of the parents of children and if the are carrying a
     * disease. If they carry a disease the parents their ID's (inner map) are linked to the to the child (outer map).
     * After this is done, the Maps are transformed to JSON objects and these JSON objects are turned into Strings.
     * @param probParents The calculated probabilities which must be added to the JSON data
     * @param nodes The persons (nodes) that are present in the pedigree
     * @return String of JSON object which is send back to the user and updates the pedigree
     */
    public String probChilds(List<Map<String, String>> probParents, ArrayList<String> nodes) {
        List<Map<String, String>> nodesToMap =
                new ArrayList<>();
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

        Iterator<Map<String, String>> iteratorParents = probParents.iterator();
        HashMap<String, HashMap<String, String>> outerMap = new HashMap<String, HashMap<String, String>>();
        HashMap<String, String> innerMap1 = new HashMap<String, String>();
        ArrayList<String> innerKeys = new ArrayList<>();
        while (iteratorParents.hasNext()) {
            Map<String, String> parent = iteratorParents.next();
            System.out.println(parent);
            innerMap1.put(parent.get("name"), parent.get("probability"));
            innerKeys.add(parent.get("name"));
        }
        //System.out.println(parentNamesProbs);

        Iterator<Map<String, String>> iteratorNodes =
                nodesToMap.iterator();
        double probs = 0;
        for (String key : innerMap1.keySet()) {

            probs += Double.parseDouble(innerMap1.get(key));
        }
        //System.out.println(probs);
        ArrayList<String> outerKeys = new ArrayList<>();
        while (iteratorNodes.hasNext()) {
            Map<String, String> node = iteratorNodes.next();
            if (innerMap1.containsKey(node.get("father")) || innerMap1.containsKey(node.get("mother"))) {
                outerMap.put(node.get("name"), innerMap1);
                outerKeys.add(node.get("name"));
                node.put("probability", String.valueOf(probs));
            }
            if (node.containsKey("noparents")) {
                node.remove("probability");
            }
            Set<String> nodeKeys = node.keySet();
            for (String key : nodeKeys) {
                if (key.contains("diagnosis_age") && outerKeys.contains(node.get("name"))) {
                    //System.out.println("this person is ill");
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

        System.out.println(outerMap);

        for (var Entry : outerMap.entrySet()) {
            String keys = Entry.getKey();
            // ...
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

        ObjectMapper mapper = new ObjectMapper();
        ArrayList<String> jsonPedigreeInput = new ArrayList<>();
        for (Map<String, String> map : nodesToMap) {

            try {

                // convert map to JSON string
                String json = mapper.writeValueAsString(map);

                jsonPedigreeInput.add(json);

                json = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(map);

                //System.out.println(json);   // pretty-print

            } catch (JsonProcessingException e) {
                e.printStackTrace();
            }
        }
        String jsonPedigreeInputString = "";
        jsonPedigreeInputString = jsonPedigreeInput.toString();
        System.out.println(jsonPedigreeInputString);

        return jsonPedigreeInputString;
    }
}
