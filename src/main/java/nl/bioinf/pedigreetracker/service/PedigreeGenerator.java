package nl.bioinf.pedigreetracker.models;

import org.json.JSONArray;
import org.json.JSONObject;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PedigreeGenerator {

    public void start(String jsonData) {
        PedigreeGenerator pedigreeGenerator = new PedigreeGenerator();
        System.out.println(pedigreeGenerator.findDisease(createPedigree(jsonData)));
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
