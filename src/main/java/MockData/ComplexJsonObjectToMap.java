package MockData;

import io.restassured.RestAssured;

import java.util.Map;

public class ComplexJsonObjectToMap {

    public static void main(String[] args) {

        Map jsonPayload= RestAssured.get("https://run.mocky.io/v3/10710dbc-9cf0-42a2-8f3c-2d518ba15011").as(Map.class);

       Map<String,String> skillsMap =(Map<String, String>) jsonPayload.get("skills");

        System.out.println(skillsMap);
        System.out.println(skillsMap.get("name"));
        System.out.println(skillsMap.get("proficiency"));
    }
}
