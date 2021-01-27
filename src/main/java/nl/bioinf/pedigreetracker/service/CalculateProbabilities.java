/*
 * Copyright (c) 2021 Martijn van der Werff and Dennis Scheper.
 * Licensed under GPLv3. See LICENSE.
 */

package nl.bioinf.pedigreetracker.service;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CalculateProbabilities {

    public void start(String jsonData) {
        CalculateProbabilities calculateProbabilities = new CalculateProbabilities();
        System.out.println(calculateProbabilities.findDisease(createPedigree(jsonData)));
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

    public ArrayList<String> findDisease(ArrayList<String> jsonStrings) {

        Pattern diseasePattern = Pattern.compile("top_level");
        ArrayList<String> matchingObjects = new ArrayList<>();

        for (String s : jsonStrings) {
            Matcher match = diseasePattern.matcher(s);
            while (match.find()) {
                matchingObjects.add(s);
            }
        }

        return matchingObjects;
    }

}
