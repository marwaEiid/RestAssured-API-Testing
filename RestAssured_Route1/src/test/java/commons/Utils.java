package commons;

import io.restassured.path.json.JsonPath;

public class Utils {

    //This method takes a raw Json response as a string and converts it into a  JsonPath object for easy querying.
    public  static JsonPath rawToJson(String response){
        JsonPath jsP = new JsonPath(response);
        return jsP;
    }



}
