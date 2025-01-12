package org.example;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

public class HeadersExample {

    @Test
    public void passHeader()
    {
        RestAssured.given().log().all().header("Header1", "value1")
                .header("Header2", "value1","value2","value3").when().get();
    }

    @Test
    public void passHeader2()
    {
        RestAssured.given().log().all().header("Header1", "value1")
                .header("Header2", "value1" ).when().get();
    }
}
