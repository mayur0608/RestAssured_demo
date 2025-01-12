package JsonPathExamples;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;

public class WithoutInlineAssertions {

    public static void main(String[] args) {

        String jsonResponse = "";
        jsonResponse = RestAssured.given().log().all().baseUri("https://restful-booker.herokuapp.com/auth")
                .body("{\n" +
                        "    \"username\" : \"admin\",\n" +
                        "    \"password\" : \"password123\"\n" +
                        "}")
                .contentType(ContentType.JSON).when().post().then().log().all().extract().asString();
        JsonPath jsonPath = new JsonPath(jsonResponse);
        Assert.assertNotNull(jsonPath.get("token"));

    }
}