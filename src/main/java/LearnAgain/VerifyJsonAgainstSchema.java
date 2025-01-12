package LearnAgain;

import io.restassured.module.jsv.JsonSchemaValidator;
import org.hamcrest.MatcherAssert;

import java.io.File;

public class VerifyJsonAgainstSchema {
    public static void main(String[] args) {
        String json= "{\n" +
                "    \"bookingid\": 1,\n" +
                "    \"booking\": {\n" +
                "        \"firstname\": \"Jim\",\n" +
                "        \"lastname\": \"Brown\",\n" +
                "        \"totalprice\": 111,\n" +
                "        \"bookingdates\": {\n" +
                "            \"checkin\": \"2018-01-01\",\n" +
                "            \"checkout\": \"2019-01-01\",\n" +
                "            \"try\": \"mayur\"\n" +
                "        },\n" +
                "        \"additionalneeds\": \"Breakfast\"\n" +
                "    }\n" +
                "}";
        MatcherAssert.assertThat(json,JsonSchemaValidator.matchesJsonSchema
                (new File("src/main/java/Schemas/CreateBookingResponseSchema.json")));

    }
}
