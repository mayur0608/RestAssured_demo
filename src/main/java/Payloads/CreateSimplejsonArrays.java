package Payloads;

import io.restassured.RestAssured;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CreateSimplejsonArrays {

    public static void main(String[] args) {
        Map<String,Object> empDetails = new HashMap<String,Object>();
        empDetails.put("id","1");
        empDetails.put("first_name","Trenna");
        empDetails.put("last_name","Spatarul");
        empDetails.put("email","tspatarul0@nymag.com");
        empDetails.put("gender","Female");


        Map<String,Object> empDetails2 = new HashMap<String,Object>();
        empDetails2.put("id","2");
        empDetails2.put("first_name","Thorin");
        empDetails2.put("last_name","Martusewicz");
        empDetails2.put("email","tmartusewicz1@businessinsider.com");
        empDetails2.put("gender","Male");


        List<Map<String,Object>> allEmp = new ArrayList<>();

        allEmp.add(empDetails);
        allEmp.add(empDetails2);

        RestAssured.given().log().all().body(allEmp).get();

    }
}
