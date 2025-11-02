package JsonPathExamples;

import io.restassured.RestAssured;

import java.util.List;
import java.util.Map;

public class ConvertJsonArrayResponseToList {

    public static void main(String[] args) {

      List<Object> allEmployees =RestAssured.get("https://run.mocky.io/v3/627e787a-0950-4a60-9ad8-2cae7bc6afe8")
                .as(List.class);
        System.out.println(allEmployees.size());

        Map<String,Object> emp1 = (Map<String, Object>) allEmployees.get(0);

        String firstEmpName = (String)emp1.get("firstname");
        System.out.println(firstEmpName);


    }
}
