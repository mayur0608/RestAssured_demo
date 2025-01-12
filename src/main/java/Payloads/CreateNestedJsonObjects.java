package Payloads;

import io.restassured.RestAssured;

import java.util.LinkedHashMap;
import java.util.Map;

public class CreateNestedJsonObjects {

    public static void main(String[] args) {
        Map<String, Object> jsonObjectPayload = new LinkedHashMap<>();
        jsonObjectPayload.put("id",1);
        jsonObjectPayload.put("first_name","mayur");
        jsonObjectPayload.put("last_name","baghla");
        jsonObjectPayload.put("married",true);
        jsonObjectPayload.put("salary",123.45);

        Map<String,Object> addressMap = new LinkedHashMap<>();

        addressMap.put("no","#18");
        addressMap.put("streetName","404 Not found");
        addressMap.put("city","Noida");
        addressMap.put("state","UttarPradesh");

        jsonObjectPayload.put("address", addressMap);

        RestAssured.given().log().all().body(jsonObjectPayload).get();

    }
}
