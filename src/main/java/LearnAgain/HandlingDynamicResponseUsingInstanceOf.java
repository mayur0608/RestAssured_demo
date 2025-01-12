package LearnAgain;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import java.util.List;
import java.util.Map;

public class HandlingDynamicResponseUsingInstanceOf {

    public static void main(String[] args) {
        Response response =
                RestAssured.get("https://run.mocky.io/v3/5881e84b-7348-45c2-9275-c156d92a45bd");

       // List responseAsList = response.as(List.class);
        //System.out.println(responseAsList.size());

        Object responseAsObject=response.as(Object.class);
        if(responseAsObject instanceof List)
        {
            List responseAsList = (List) responseAsObject;
            System.out.println(responseAsList.size());
        } else if (responseAsObject instanceof  Map) {

            Map responseAsMap = (Map) responseAsObject;
            System.out.println(responseAsMap.keySet());


        }
    }
}
