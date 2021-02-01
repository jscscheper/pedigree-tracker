package nl.bioinf.pedigreetracker.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.IOException;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import com.fasterxml.jackson.databind.ObjectMapper;

public class CalculateProbabilities {

    public String start(String jsonData) {
        CalculateProbabilities pedigreeGenerator = new CalculateProbabilities();
        ArrayList<String> formatForDiseaseFinder =  pedigreeGenerator.createPedigree(jsonData);
        ArrayList<String> diseaseNodes = pedigreeGenerator.findCalcNodes(formatForDiseaseFinder);
        List<Map<String, String>> diseasesChecked = checkDiseaseType(diseaseNodes);
        String probabilitiesAdded = "";
        probabilitiesAdded = probChilds(diseasesChecked, formatForDiseaseFinder);
        return probabilitiesAdded;
    }

    public ArrayList<String> createPedigree(String jsonString) {
        ArrayList<String> array = new ArrayList<>();
        JSONArray jsonArray = new JSONArray(jsonString);

        for(int i=0; i<jsonArray.length(); i++) {
            JSONObject jsonObject = jsonArray.getJSONObject(i);
            String jsonObjectAsString = jsonObject.toString();
            array.add(jsonObjectAsString);
        }
        return array;

    }
    /* Only for recessive trait */
    public ArrayList<String> findCalcNodes(ArrayList<String> jsonStrings) {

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
        //System.out.println(listOfMaps);

        for (Map<String, String> map : listOfMaps) {
            int amountDominantDiseases = 0;
            int amountRecessiveDiseases = 0;
            double probDom = 0;
            double probRec = 0;
            double totalProb = 0;
            amountDominantDiseases = Integer.parseInt(map.get("Dominant"));
            amountRecessiveDiseases = Integer.parseInt(map.get("Recessive"));
            for (int i = 0; i < amountDominantDiseases; i++) {
                probDom += 1;
                }
            for (int i = 0; i < amountRecessiveDiseases; i++) {
                probRec += 0.5;
            }
            totalProb += (probDom * probRec);
            map.put("probability", String.valueOf(totalProb));
            map.remove("Dominant");
            map.remove("Recessive");
        }
        //System.out.println(listOfMaps);
        return listOfMaps;
    }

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
        HashMap<String, String> parentNamesProbs = new HashMap<>();
        while (iteratorParents.hasNext()) {
            Map<String, String> parent = iteratorParents.next();
            parentNamesProbs.put(parent.get("name"), parent.get("probability"));
        }
        //System.out.println(parentNamesProbs);

        Iterator<Map<String, String>> iteratorNodes =
                nodesToMap.iterator();
        double probs = 0;
        for (String key : parentNamesProbs.keySet()) {
            probs += Double.parseDouble(parentNamesProbs.get(key));
        }
        //System.out.println(probs);
        while (iteratorNodes.hasNext()) {
            Map<String, String> node = iteratorNodes.next();
            if (parentNamesProbs.containsKey(node.get("father")) || parentNamesProbs.containsKey(node.get("mother"))) {
                node.put("probability", String.valueOf(probs));
            }
            if (node.containsKey("noparents")) {
                node.remove("probability");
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

                System.out.println(json);   // pretty-print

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
