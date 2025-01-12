package org.example;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import org.hamcrest.Matchers;

import java.util.concurrent.TimeUnit;

public class MeasureResponseTIme {


    public static void main(String[] args) {

        Response response =RestAssured.given().log().all().baseUri("https://restful-booker.herokuapp.com/").basePath("booking").body("{\"firstname\" : \"Jim\",\n" +
                "    \"lastname\" : \"Brown\",\n" +
                "    \"totalprice\" : 111,\n" +
                "    \"depositpaid\" : true,\n" +
                "    \"bookingdates\" : {\n" +
                "        \"checkin\" : \"2018-01-01\",\n" +
                "        \"checkout\" : \"2019-01-01\"\n" +
                "    },\n" +
                "    \"additionalneeds\" : \"Breakfast\"\n" +
                "}").contentType(ContentType.JSON).post();

        long responseTimeInMs=response.time();
        System.out.println("response time in milli seconds "+responseTimeInMs);

        //if we need to get time in different unit

        long timeInSeconds = response.timeIn(TimeUnit.SECONDS);
        System.out.println("response time in seconds "+timeInSeconds);


        //--------------------------------------//

        long responseTimeInMs1=response.getTime();
        System.out.println("response time in milli seconds "+responseTimeInMs1);

        //if we need to get time in different unit

        long timeInSeconds1 = response.getTimeIn(TimeUnit.SECONDS);
        System.out.println("response time in seconds "+timeInSeconds1);


        //in hamcrest matchers
        response.then().time(Matchers.lessThan(5000L));

        response.then().time(Matchers.lessThan(5000L));

    }
}
