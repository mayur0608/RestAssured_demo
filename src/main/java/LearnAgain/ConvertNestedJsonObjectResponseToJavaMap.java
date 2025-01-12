package LearnAgain;

import io.restassured.RestAssured;

import java.util.Map;

public class ConvertNestedJsonObjectResponseToJavaMap {

    public static void main(String[] args) {
        Map jsonResponseMap= RestAssured.get("https://run.mocky.io/v3/e6595ae2-7ad7-4245-a423-c0f4ba23808b").as(Map.class);


        String firstname = (String)jsonResponseMap.get("first_name");
        System.out.println(firstname);
        Map<String,String> skillsMap = (Map<String, String>) jsonResponseMap.get("skills");
        String skill_name= skillsMap.get("name");
        String proficiency=skillsMap.get("proficiency");
        System.out.println(skill_name);
        System.out.println(proficiency );



    }
    }

