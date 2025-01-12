package LearnAgain;

import io.restassured.RestAssured;

public class MockyDesign {

    public static void main(String[] args) {

        RestAssured.given().log().all()
                .get("https://run.mocky.io/v3/bb6173ca-09c1-40c5-bfb8-b195cfac4768").
    then().log().all();





    }
}

