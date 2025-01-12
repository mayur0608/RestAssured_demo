package JsonPathExamples;

import io.restassured.module.jsv.JsonSchemaValidator;
import org.hamcrest.MatcherAssert;

import java.io.File;

public class VerifyJsonAgainstSchema {
    public static void main(String[] args) {
    String json= "{\r\n" +
            "    \"firstname\" : \"Amod\",\r\n" +
            "    \"lastname\" : \"Mahajan\",\r\n" +
            "    \"totalprice\" : 101,\r\n" +
            "    \"depositpaid\" : false,\r\n" +
            "    \"bookingdates\" : {\r\n" +
            "        \"checkin\" : \"2021-01-01\",\r\n" +
            "        \"checkout\" : \"2021-01-01\"\r\n" +
            "    },\r\n" +
            "    \"additionalneeds\" : \"Lunch\"\r\n" +
            "}";

        MatcherAssert.assertThat(json,
        JsonSchemaValidator.matchesJsonSchema(new File("src/main/java/JsonPathExamples/CreateBookingResponseSchema.json")));
    }
}
