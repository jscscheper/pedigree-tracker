package nl.bioinf.pedigreetracker.service;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

public class PedigreeGenerator {

    public ArrayList<String> createPedigree(String jsonString) {
        ArrayList<String> array = new ArrayList<>();
        JSONArray jsonArray = new JSONArray(jsonString);

        for(int i=0; i<jsonArray.length(); i++) {
            JSONObject jsonObject = jsonArray.getJSONObject(i);
            String jsonObjectAsString = jsonObject.toString();
            array.add(jsonObjectAsString);
        }

        System.out.println(array.get(0));

        return array;
    }

    

}
