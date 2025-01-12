package JsonPathExamples;

import io.restassured.path.json.JsonPath;
import org.testng.annotations.Test;
public class JsonPathTest {

@Test
public void jsonPathDemo()
{
String json = "{\n" +
        "  \"firstname\": \"Jim\",\n" +
        "  \"lastname\": \"Brown\"\n" +
        "}";

    //Get Json path instance of the JsonPath class
    JsonPath jsonPath =new JsonPath(json);
    String fn=    jsonPath.getString("firstname");
    System.out.println(fn);

}
}
