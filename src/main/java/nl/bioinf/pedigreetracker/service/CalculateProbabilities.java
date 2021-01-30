package nl.bioinf.pedigreetracker.service;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CalculateProbabilities {

    public void start(String jsonData) {
        JSONArray d = new JSONArray(jsonData);
        for (int i = 0; i < d.length(); i++) {
            System.out.println(d.get(i));
        }

        ArrayList<String> jsonArray = jsonStringToArray(jsonData);
        findDisease(jsonArray);
        //ArrayList<String> illPersons = findCalcNodes(jsonArray);
        //calculateOdds(illPersons, jsonArray);
    }

    private ArrayList<String> jsonStringToArray(String jsonString) throws JSONException {
        ArrayList<String> stringArray = new ArrayList<>();
        JSONArray jsonArray = new JSONArray(jsonString);

        for (int i = 0; i < jsonArray.length(); i++) {
            stringArray.add(jsonArray.getJSONObject(i).toString());
        }
        System.out.println(stringArray);
        return stringArray;
    }

    private String findDisease(ArrayList<String> json) {
        String test = "age_diagnosis_age";
        System.out.println("test : " + test.matches("(\\w)+_diagnosis_age"));
        return "";
    }

    /* Only for recessive trait */
    public ArrayList<String> findCalcNodes(ArrayList<String> jsonStrings) {

        Pattern toplevelPattern = Pattern.compile("top_level");
        Pattern diseasePattern = Pattern.compile("diagnosis_age");

        ArrayList<String> needCalculation = new ArrayList<>();

        for (String s : jsonStrings) {

            Matcher matchDisease = diseasePattern.matcher(s);
            Matcher matchToplevel = toplevelPattern.matcher(s);
            JSONObject jsonObject = new JSONObject(s);

            if (matchDisease.find() && matchToplevel.find()) {
                jsonObject.put("probability", "100%");
            } else {
                needCalculation.add(jsonObject.toString());
            }
        }
        return needCalculation;
    }

    /* For recessive only */
    public void calculateOdds(ArrayList<String> nodesToCalculate, ArrayList<String> jsonString) {

        Pattern diseasePattern = Pattern.compile("diagnosis_age");
        Pattern motherPattern = Pattern.compile("mother");
        Pattern fatherPattern = Pattern.compile("father");

        String diseaseId = "";
        int alleleRecessiveFather = 0;
        int alleleRecessiveMother = 0;

        if (nodesToCalculate.size() == 0) {
            System.out.println("Nothing to calculate here");
        } else {
            for (String s : jsonString) {
                JSONObject jsonObject = new JSONObject(s);
                Matcher matchDisease = diseasePattern.matcher(s);
                if (matchDisease.find()) {
                    diseaseId = jsonObject.getString("name");
                }
            }

            String motherId = "";
            String fatherId = "";
            Pattern toplevelPattern = Pattern.compile("top_level");

            for (String node : nodesToCalculate) {
                Matcher matchToplevel = toplevelPattern.matcher(node);
                if (! matchToplevel.find()) {
                    JSONObject jsonObject = new JSONObject(node);
                    Matcher matchMother = motherPattern.matcher(node);
                    Matcher matchFather = fatherPattern.matcher(node);
                    if (matchMother.find()) {
                        motherId = jsonObject.getString("mother");
                        if (motherId.equals(diseaseId)) {
                            alleleRecessiveMother = 1;
                        }
                    }
                    if (matchFather.find()) {
                        fatherId = jsonObject.getString("father");
                        if (fatherId.equals(diseaseId)) {
                            alleleRecessiveFather = 1;
                        }
                    }
                }
            }

            String probOne = "";
            String probTwo = "";

            if (alleleRecessiveFather == 1 || alleleRecessiveMother == 1) {

                probOne = "50%";
                probTwo = "100%";
                System.out.println("Probability 1: " + probOne + "\n" + "Probability 2:" + probTwo);
            }
        }
    }
}
