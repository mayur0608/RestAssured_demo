package Basics;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.hamcrest.Matcher;
import org.hamcrest.Matchers;

public class MeasureResponseTime {


    public static void main(String[] args) {



        RequestSpecification requestSpecification = RestAssured.given()
                .baseUri("https://restful-booker.herokuapp.com/").contentType(ContentType.JSON);
        ResponseSpecification responseSpecification = RestAssured.expect()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .time(Matchers.lessThan(5000L));

        RestAssured.given()
                .log()
                .all()
                .spec(requestSpecification).basePath("booking/{id}").pathParam("id",1)

                .when().get().then().log().all().spec(responseSpecification);




    }
}
