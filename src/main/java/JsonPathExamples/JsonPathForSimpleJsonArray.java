package JsonPathExamples;

import io.restassured.path.json.JsonPath;

public class JsonPathForSimpleJsonArray {

    public static void main(String[] args) {
        String jsonArray="[{\n" +
                "  \"firstname\": \"Jim\",\n" +
                "  \"lastname\": \"Brown\",\n" +
                "  \"age\": 28,\n" +
                "  \"address\":[ {\n" +
                "    \"flatNo\": 401,\n" +
                "    \"building\": \"ABC\",\n" +
                "    \"streetName\": \"XYZ\",\n" +
                "    \"pin\": 12345\n" +
                "  },\n" +
                "    {\n" +
                "    \"flatNo\": 805,\n" +
                "    \"building\": \"DEF\",\n" +
                "    \"streetName\": \"YUO\",\n" +
                "    \"pin\": 889\n" +
                "  }\n" +
                "  ],\n" +
                "  \"Salary\": 10000,\n" +
                "  \"Married\": true\n" +
                "},\n" +
                "\n" +
                " {\n" +
                "  \"firstname\": \"Mayur\",\n" +
                "  \"lastname\": \"Baghla\",\n" +
                "  \"age\": 35,\n" +
                "  \"address\":[ {\n" +
                "    \"flatNo\": 906,\n" +
                "    \"building\": \"WRR\",\n" +
                "    \"streetName\": \"QSC\",\n" +
                "    \"pin\": 12345\n" +
                "  },\n" +
                "    {\n" +
                "    \"flatNo\": 923,\n" +
                "    \"building\": \"QOK\",\n" +
                "    \"streetName\": \"PLK\",\n" +
                "    \"pin\": 889\n" +
                "  }]\n" +
                "   ,\n" +
                "  \"Salary\": 20000,\n" +
                "  \"Married\": true\n" +
                "    \n" +
                "    }]";

        JsonPath jsonPath = new JsonPath(jsonArray);

     String firstAddress=    jsonPath.getString("[1].address[1].flatNo");

        System.out.println(firstAddress);

        System.out.println(jsonPath.getList("[0].address.flatNo"));
        System.out.println(jsonPath.getList("address.flatNo"));
    }
}
