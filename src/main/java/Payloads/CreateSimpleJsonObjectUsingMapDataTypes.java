package Payloads;

import io.restassured.RestAssured;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class CreateSimpleJsonObjectUsingMapDataTypes {
    public static void main(String[] args) {
        Map<String,Object> jsonObjectPayload = new LinkedHashMap<>();

        jsonObjectPayload.put("id",1);
        jsonObjectPayload.put("first_name","mayur");
        jsonObjectPayload.put("last_name","baghla");
        jsonObjectPayload.put("married",true);
        jsonObjectPayload.put("salary",123.45);


        RestAssured.given().log().all().body(jsonObjectPayload).get();
    }
}
