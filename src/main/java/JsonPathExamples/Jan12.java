package JsonPathExamples;

import io.restassured.path.json.JsonPath;

import java.io.File;
import java.util.List;

public class Jan12 {

    public static void main(String[] args) {
        String jsonObject="{\n" +
                "  \"firstname\" : \"Jim\",\n" +
                "  \"lastname\": \"Brown\",\n" +
                "  \"age\":28,\n" +
                "  \"address\":\"Noida\",\n" +
                "  \"Salary\": 10.50,\n" +
                "  \"Married\":true\n" +
                "}";

        String jsonObject2="{\n" +
                "  \"firstname\" : \"Jim\",\n" +
                "  \"lastname\": \"Brown\",\n" +
                "  \"age\":28,\n" +
                "  \"address\" : {\n" +
                "    \"flatNo\": 401,\n" +
                "    \"building\" : \"ABC\",\n" +
                "    \"streetName\" :\"XYZ\",\n" +
                "    \"pin\":12345\n" +
                "    \n" +
                "  },\n" +
                "  \"Salary\": 10000,\n" +
                "  \"Married\":true\n" +
                "}";

//        JsonPath jsonPath = new JsonPath(jsonObject);
//
//        System.out.println(jsonPath.getString("address"));
//        JsonPath jsonPath2 = new JsonPath(jsonObject2);
//        Object object = jsonPath2.get("address.streetName");
//        System.out.println(object);


        String filePath= System.getProperty("user.dir")+ "/src/main/java/JsonPathExamples/People.json";
        File jsonArrayfile =new File(filePath);

        JsonPath jsonPath3 = new JsonPath(jsonArrayfile);
        System.out.println( jsonPath3.getString("[0].first_name"));
        System.out.println( jsonPath3.getList("first_name"));

        List<String> allFirstnames = jsonPath3.getList("first_name");
        System.out.println(allFirstnames);
       List<String> allFirstNamesMale = jsonPath3.getList("findAll{it.gender=='Male'}.first_name");
        System.out.println(allFirstNamesMale);
        System.out.println(jsonPath3.getString("find{it.first_name=='Lothaire' & it.last_name=='Benazet'}.email")) ;

    }
}
