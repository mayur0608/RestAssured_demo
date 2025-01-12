package JsonPathExamples;

import io.restassured.path.json.JsonPath;

public class JsonPathForNestedJsonObject {
    public static void main(String[] args) {
        String jsonObject="{\n" +
                "  \"firstname\" : \"Jim\",\n" +
                "  \"lastname\": \"Brown\",\n" +
                "  \"age\":28,\n" +
                "  \"address\" : {\n" +
                "    \"flatNo\": 401,\n" +
                "    \"building\" : \"ABC\",\n" +
                "    \"streetName\" :\"XYZ\",\n" +
                "    pin:12345\n" +
                "    \n" +
                "  },\n" +
                "  \"Salary\": 10000,\n" +
                "  \"Married\":true\n" +
                "}";

        JsonPath jsonPath = new JsonPath(jsonObject);
        String fn =jsonPath.getString("firstname");
        System.out.println(fn);


        int age = jsonPath.getInt("age");
        System.out.println(age);

        boolean isMarried = jsonPath.getBoolean("Married");

        System.out.println(isMarried);
    }
}
