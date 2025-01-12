package RequestSpecifications;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class MultipleBookingsWithRequestSpec {

    RequestSpecification requestSpecification;
    @BeforeClass
    public void setupRequestSpec()
    {
    requestSpecification= RestAssured.given();
    requestSpecification.log().all().baseUri("https://restful-booker.herokuapp.com/")
            .basePath("booking")
            .body("{\r\n" +
                    "    \"firstname\" : \"Amod\",\r\n" +
                    "    \"lastname\" : \"Mahajan\",\r\n" +
                    "    \"totalprice\" : 15,\r\n" +
                    "    \"depositpaid\" : false,\r\n" +
                    "    \"bookingdates\" : {\r\n" +
                    "        \"checkin\" : \"2021-01-01\",\r\n" +
                    "        \"checkout\" : \"2021-01-01\"\r\n" +
                    "    },\r\n" +
                    "    \"additionalneeds\" : \"Lunch\"\r\n" +
                    "}")
            .contentType(ContentType.JSON);
    }

    @Test
    public void createBooking()
    {
        RestAssured
                .given()
                .spec(requestSpecification)
                // Hit the request and get the response
                .post()
                // Validate the response
                .then()
                .log()
                .all()
                .statusCode(200);
    }
}
