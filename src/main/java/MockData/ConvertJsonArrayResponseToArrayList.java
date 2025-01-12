package MockData;

import io.restassured.RestAssured;
import io.restassured.common.mapper.TypeRef;

import java.util.List;
import java.util.Map;

public class ConvertJsonArrayResponseToArrayList {

    public static void main(String[] args) {

        List<Map<String, Object>> allEmp=RestAssured.get("https://run.mocky.io/v3/04bb6dbe-fe1c-4d06-a83e-8bea3e326a24")
        //        .as(List.class);
                .as(
                        new TypeRef<List<Map<String,Object>>>(){}
                );

        System.out.println( allEmp.size());

        Map<String,Object> emp1 = (Map<String, Object>) allEmp.get(1);
        System.out.println(emp1);
    }
}
