package MockData;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import java.util.List;
import java.util.Map;

public class HandlingDynamicJsonResponseUsingInstanceOf {
    public static void main(String[] args) {

       Response response =  RestAssured.get("https://run.mocky.io/v3/74b1d9af-8ca6-4115-be30-7a0c14123f4a");
             Object responseObject  = response.as(Object.class);

             if(responseObject instanceof List)
             {
                 List responseList= (List) responseObject;
                 System.out.println(responseList.size());
             } else if (responseObject instanceof Map) {
                 Map responseMap= (Map) responseObject;
                 System.out.println(responseMap.keySet());
                 
             }


        //System.out.println(responseMap.keySet());
    }
}
