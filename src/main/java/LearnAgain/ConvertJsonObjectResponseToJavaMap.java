package LearnAgain;

import io.restassured.RestAssured;

import java.util.Map;

public class ConvertJsonObjectResponseToJavaMap {

    public static void main(String[] args) {
        Map jsonResponseMap= RestAssured.get("https://run.mocky.io/v3/bb6173ca-09c1-40c5-bfb8-b195cfac4768").as(Map.class);


        String firstname = (String)jsonResponseMap.get("first_name");
        System.out.println(firstname);
            jsonResponseMap.keySet().forEach(k-> System.out.println(k));

            jsonResponseMap.values().forEach(t-> System.out.println(t));
    }
    }

