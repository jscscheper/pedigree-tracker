package nl.bioinf.pedigreetracker.service;

import org.json.JSONArray;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CalculateProbabilities {

    public void start(String jsonData) {
        CalculateProbabilities pedigreeGenerator = new CalculateProbabilities();
        ArrayList<String> toFindDisease =  pedigreeGenerator.createPedigree(jsonData);
        ArrayList<String> illPersons = findIllPersons(toFindDisease);
        pedigreeGenerator.calculateOdds(illPersons, jsonData);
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
    public ArrayList<String> findIllPersons(ArrayList<String> jsonStrings) {

        Pattern toplevelPattern = Pattern.compile("top_level");
        Pattern diseasePattern = Pattern.compile("diagnosis_age");
        int startOdds = 0;
        ArrayList<String> illPersons = new ArrayList<>();
        for (String s : jsonStrings) {

            Matcher matchDisease = diseasePattern.matcher(s);
            Matcher matchToplevel = toplevelPattern.matcher(s);
            JSONObject jsonObject = new JSONObject(s);

            if (matchDisease.find() && matchToplevel.find()) {
                startOdds++;
                illPersons.add(jsonObject.get("name").toString());
            } else if (matchDisease.find()) {
                startOdds++;
                illPersons.add(jsonObject.get("name").toString());
            }
        }
        if (startOdds == 1) {
            System.out.println("Starting ill amount is: " + startOdds + "\nThis is the ill persons ID: " + Arrays.toString(illPersons.toArray()));
        } else if (startOdds == 2) {
            System.out.println("Starting ill amount is 2, two persons ill" + "\nThese are the ill persons: " + Arrays.toString(illPersons.toArray()));
        } else {
            System.out.println("Starting ill amount is 0, no person ill");
        }
        System.out.println(illPersons);
        return illPersons;
    }

    public void calculateOdds(ArrayList<String> illPersons, String jsonString) {

        double startOdds = 0;
        String mother = "";
        String father = "";

        if (illPersons.size() == 0) {
            System.out.println("There are no people ill, the start odds are: " + startOdds);
        }
        JSONArray jsonArray = new JSONArray(jsonString);
        for (int i = 0; i < jsonArray.length(); i++) {

            JSONObject jsonObject = jsonArray.getJSONObject(i);
            if (jsonObject.has("mother")) {
                mother = jsonObject.getString("mother");
            }
            if (jsonObject.has("father")) {
                father = jsonObject.getString("father");
            }
        }
        for (String person : illPersons) {
            if (illPersons.size() == 2) {
                if (person.matches(mother) && person.matches(father)) {
                    System.out.println("Odds: 100");
                }
            }
            else {
                if (person.matches(mother) || person.matches(father)) {
                    System.out.println("Odds: 50");
                }
            }
        }
    }
}
