package pojoExamples;

import io.restassured.RestAssured;

public class DummyApiForStrudent {
    public static void main(String[] args) {

        Student student =new Student();
        student.setFirst_name("Mayur");
        student.setLast_name("Baghla");
        student.setAccountNo(3123);
        student.setBalance(3423);
        student.setEmail("ffs@f.com");
        student.setGender("male ");
        RestAssured.given().log().all().body(student).when().get().then().log().all();
    }


}
