package org.example;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;

public class GetBooking {
    public static void main(String[] args) {
        //Build
        Response response = RestAssured.given().log().all()
               .baseUri("https://restful-booker.herokuapp.com/")
        .basePath("booking/{id}").pathParam("id",4273)
                .when().get().then().log().all().statusCode(200).extract().response();


        //JsonPath jp = new JsonPath(response);

        //System.out.println(jp.get());



    }

}
