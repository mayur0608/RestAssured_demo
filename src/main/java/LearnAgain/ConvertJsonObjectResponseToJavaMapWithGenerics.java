package LearnAgain;

import io.restassured.RestAssured;
import io.restassured.common.mapper.TypeRef;

import java.util.Map;

public class ConvertJsonObjectResponseToJavaMapWithGenerics {

    public static void main(String[] args) {
        Map<String,Object> jsonResponseMap= RestAssured.get("https://run.mocky.io/v3/bb6173ca-09c1-40c5-bfb8-b195cfac4768")
                .as(new TypeRef<Map<String,Object>>(){});

        String firstname = (String)jsonResponseMap.get("first_name");
        System.out.println(firstname);

    }
    }

