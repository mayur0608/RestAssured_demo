package JsonPathExamples;

import io.restassured.RestAssured;

import java.util.List;
import java.util.Map;

public class ConvertJsonObjectResponseToJavaList {


    public static void main(String[] args) {
       List<Object> allEmp = RestAssured.get("https://run.mocky.io/v3/ada963dc-dbf2-46f3-8b69-8335c54f1758").as(List.class);

        System.out.println(allEmp.size());

        Map<String,Object> emp1 = (Map<String, Object>) allEmp.get(0);
        System.out.println(emp1);
        System.out.println(emp1.get("last_name"));

    }
}
