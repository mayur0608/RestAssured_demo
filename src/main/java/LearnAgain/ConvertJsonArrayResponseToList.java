package LearnAgain;

import io.restassured.RestAssured;
import io.restassured.common.mapper.TypeRef;

import java.sql.SQLOutput;
import java.util.List;
import java.util.Map;

public class ConvertJsonArrayResponseToList {
    public static void main(String[] args) {

//using list
        List<Map<String,Object>>   allEmp =  RestAssured.get("https://run.mocky.io/v3/00a75016-6bbd-4ebf-a969-0d7b08d470bf")
             //   .as(List.class);
                     .as(new TypeRef<List<Map<String,Object>>>(){});
        System.out.println( allEmp.size());
        Map<String,Object> emp1 = allEmp.get(0);
        String firstName = (String) emp1.get("first_name");
        System.out.println(firstName);
      //  Map<String,Object> emp1 = (Map<String, Object>) allEmp.get(0);

        //System.out.println(emp1.get("first_name"));
    }
}
