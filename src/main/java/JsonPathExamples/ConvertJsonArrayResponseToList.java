package JsonPathExamples;

import io.restassured.RestAssured;

import java.util.List;

public class ConvertJsonArrayResponseToList {

    public static void main(String[] args) {

      List<Object> allEmployees =RestAssured.get("https://run.mocky.io/v3/92ea309d-3d2f-49cf-9c3d-5ab91f43c6f2")
                .as(List.class);
        System.out.println(allEmployees.size());


    }
}
