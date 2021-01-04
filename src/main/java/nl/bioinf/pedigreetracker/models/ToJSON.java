package nl.bioinf.pedigreetracker.models;
import org.json.JSONObject;

public class ToJSON {

    public static JSONObject buildJSON(PedigreeConstructor person) {
        JSONObject jsonObject = new JSONObject();

        //jsonObject.put("key", person.getKey());
        ///jsonObject.put("n", person.getName());
        //jsonObject.put("s", person.getSex());
       // jsonObject.put("m", person.getMotherKey());
       /// jsonObject.put("f", person.getFatherKey());
       /// jsonObject.put("ux", person.getWife());
       /// jsonObject.put("vir", person.getHusband());
       /// jsonObject.put("a", person.getAttributes());

        return jsonObject;
    }
}
