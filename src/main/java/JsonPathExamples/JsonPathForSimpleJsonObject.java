package JsonPathExamples;

import io.restassured.path.json.JsonPath;

public class JsonPathForSimpleJsonObject {
    public static void main(String[] args) {
        String jsonObject="{\n" +
                "  \"firstname\" : \"Jim\",\n" +
                "  \"lastname\": \"Brown\",\n" +
                "  \"age\":28,\n" +
                "  \"address\":\"Noida\",\n" +
                "  \"Salary\": 10.50,\n" +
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
