package JsonPathExamples;

import io.restassured.RestAssured;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class CreateSimpleJsonUsingMap {

    public static void main(String[] args) {
        Map<String,Object> jsonObjectPayload= new LinkedHashMap<>();

        jsonObjectPayload.put("firstName","mayur");
        jsonObjectPayload.put("lastName","baghla");
        jsonObjectPayload.put("age",67);
        jsonObjectPayload.put("city","Noida");

        RestAssured.given().log().all().body(jsonObjectPayload).when().get();
    }
}
