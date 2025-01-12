package JsonPathExamples;

import io.restassured.path.json.JsonPath;

import java.io.File;
import java.util.List;

public class JsonPathWithFilter {
    public static void main(String[] args) {
        String filePath= System.getProperty("user.dir")+ "/src/main/java/JsonPathExamples/People.json";
        File jsonArrayfile =new File(filePath);

        JsonPath jsonPath = new JsonPath(jsonArrayfile);
        System.out.println(jsonPath.getString("[0].first_name"));
        System.out.println(jsonPath.getString("first_name"));

        List<String> allFirstNames= jsonPath.getList("first_name");

        System.out.println(allFirstNames);

        List<String> allFemales = jsonPath.getList("findAll{it.gender == 'Female'}.first_name");
        System.out.println(allFemales);


        String iKnow =jsonPath.getString("find{it.first_name == 'Lothaire' & it.last_name =='Benazet'}.email");

        System.out.println(iKnow);

        //Or condition

        List<String> iKnowOr =jsonPath.getList("findAll{it.first_name == 'Lothaire' || it.last_name =='Cowser'}.email");
        System.out.println(iKnowOr);

        //conditional Filter
        List<String> iKnowId =jsonPath.getList("findAll{it.id>=3}.first_name");
        System.out.println(iKnowId);


        System.out.println(  jsonPath.getInt("size()"));


    }
}
