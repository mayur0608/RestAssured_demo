package org.example;

import io.restassured.RestAssured;
import io.restassured.config.HeaderConfig;
import io.restassured.config.RestAssuredConfig;
import org.testng.annotations.Test;

public class OverrideHeaderValues {


    @Test
    public void defaultBehavior(){
        RestAssured.given().log().all().header("Header1", "value1")
                .header("Header1", "value2").when().get();
    }

    @Test
    public void overrideHeaderValueBehavior(){
        RestAssured.given().log().all()
                .config(RestAssuredConfig.config().headerConfig(HeaderConfig.headerConfig()
                        .overwriteHeadersWithName("Header1")))
                .header("Header1", "value1")
                .header("Header1", "value2").when().get();
    }

}



