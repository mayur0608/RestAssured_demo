package JsonPathExamples;

import io.restassured.path.json.JsonPath;

import java.io.File;
import java.util.List;

public class JsonPathWithFilter1 {
    public static void main(String[] args) {
        String filePath= System.getProperty("user.dir")+ "/src/main/java/JsonPathExamples/People1.json";
        File jsonArrayfile =new File(filePath);

        JsonPath jsonPath = new JsonPath(jsonArrayfile);
        System.out.println(jsonPath.getString("data[0].first_name"));
        //System.out.println(jsonPath.getString("first_name"));

        System.out.println(jsonPath.getList("data.findAll{it.gender=='Female'}.first_name"));



    }
}
