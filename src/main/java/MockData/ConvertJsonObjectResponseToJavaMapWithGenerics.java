package MockData;

import io.restassured.RestAssured;
import io.restassured.common.mapper.TypeRef;

import java.util.Map;


public class ConvertJsonObjectResponseToJavaMapWithGenerics {
    public static void main(String[] args) {

      Map<String, Object> payload =  RestAssured.get("https://run.mocky.io/v3/8e15079a-b471-4d59-8972-65c5f76ac78e")
              .as(new TypeRef<Map<String, Object>>() {});

        String firstName = (String) payload.get("first_name");
        System.out.println(firstName);

        payload.keySet().forEach(k-> System.out.println(k));
    }
}
