package Payloads;

import io.restassured.RestAssured;

import java.util.*;

public class CreateComplexPayloadsUsingMapList {
    public static void main(String[] args) {

        //parent Json Array
        List<Map<String,Object>> finalPayload = new ArrayList<Map<String,Object>>();

        Map<String,Object> firstJsonObject = new LinkedHashMap<String,Object>();

        firstJsonObject.put("id",1);
        firstJsonObject.put("first_name","Claire");
        firstJsonObject.put("last_name","Dennerley");
        firstJsonObject.put("email","cdennerley0@uol.com.br");
        firstJsonObject.put("gender","Genderfluid");

        List<String> mobileNumber= Arrays.asList("8800618303", "9416590425");
        firstJsonObject.put("mobile",mobileNumber);

        Map<String,Object> skillSet1= new LinkedHashMap<String,Object>();
        skillSet1.put("name", "Testing");
        skillSet1.put("proficiency", "Strong");

        firstJsonObject.put("skills",skillSet1);

        finalPayload.add(firstJsonObject);

        //-----------------------------//

        Map<String,Object> secondJsonObject = new LinkedHashMap<String,Object>();

        secondJsonObject.put("id",2);
        secondJsonObject.put("first_name","Claire2");
        secondJsonObject.put("last_name","Dennerley2");
        secondJsonObject.put("email","cdennerley2@uol.com.br");
        secondJsonObject.put("gender","Genderfluid2");

        List<Map<String,Object>> skillsList = new LinkedList<Map<String,Object>>();
        skillsList.add(skillSet1);

        Map<String,Object> javaskill = new LinkedHashMap<String, Object>();
        javaskill.put("name","Java");
        javaskill.put("proficiency","Medium");

       List<String> certifications=  Arrays.asList("OCJP 11", "OCJP 12");

        javaskill.put("certifications", certifications);
        skillsList.add(javaskill);

        secondJsonObject.put("skills", skillsList);

        finalPayload.add(secondJsonObject);

        RestAssured.given().log().all().body(finalPayload).get();

    }
}
