package MockData;

import io.restassured.RestAssured;

public class MockyDesign {
    public static void main(String[] args) {

      String response =  RestAssured.given().baseUri("https://run.mocky.io/v3/e4213aae-87e1-443f-91d9-d001d5c6453d")
                .log().all().when().get().then().log().all().extract().asString();

        System.out.println(response);
    }
}
