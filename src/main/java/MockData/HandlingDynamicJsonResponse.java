package MockData;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import java.util.Map;

public class HandlingDynamicJsonResponse {
    public static void main(String[] args) {

       Response response =  RestAssured.get("https://run.mocky.io/v3/74b1d9af-8ca6-4115-be30-7a0c14123f4a");
               Map responseMap= response.as(Map.class);


        System.out.println(responseMap.keySet());
    }
}
