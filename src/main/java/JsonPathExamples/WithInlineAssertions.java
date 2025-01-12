package JsonPathExamples;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import org.hamcrest.Matcher;
import org.hamcrest.Matchers;
import org.testng.Assert;

public class WithInlineAssertions {

    public static void main(String[] args) {

         RestAssured.given().log().all().baseUri("https://restful-booker.herokuapp.com/auth")
                .body("{\n" +
                        "    \"username\" : \"admin\",\n" +
                        "    \"password\" : \"password123\"\n" +
                        "}")
                .contentType(ContentType.JSON).when().post().then().log().all().body("token", Matchers.notNullValue())

                 .body("token.length()",Matchers.is(15))
                 .body("token.length()",Matchers.equalTo(15))
                 .body("token", Matchers.matchesRegex("^[a-z0-9]+$"));

    }
}