package Payloads;

import io.restassured.RestAssured;

import java.util.HashMap;
import java.util.Map;

public class CreateSimpleJsonObjectUsingMap {
    public static void main(String[] args) {
        Map<String,String> jsonObjectPayload = new HashMap<>();

        jsonObjectPayload.put("id","1");
        jsonObjectPayload.put("first_name","mayur");
        jsonObjectPayload.put("last_name","baghla");
        jsonObjectPayload.put("married","yes");
        jsonObjectPayload.put("salary","123.45");


        RestAssured.given().log().all().body(jsonObjectPayload).get();
    }
}
