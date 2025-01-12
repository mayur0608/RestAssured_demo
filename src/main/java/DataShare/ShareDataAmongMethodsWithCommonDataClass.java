package DataShare;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;

public class ShareDataAmongMethodsWithCommonDataClass {
    @Test(priority = 1)
    public void createBooking() {
         DataStore.Booking_Id  = RestAssured.given().log().all().baseUri("https://restful-booker.herokuapp.com/")
                .basePath("booking")
                .body("{\n" +
                        "    \"firstname\" : \"Jim\",\n" +
                        "    \"lastname\" : \"Brown\",\n" +
                        "    \"totalprice\" : 111,\n" +
                        "    \"depositpaid\" : true,\n" +
                        "    \"bookingdates\" : {\n" +
                        "        \"checkin\" : \"2018-01-01\",\n" +
                        "        \"checkout\" : \"2019-01-01\"\n" +
                        "    },\n" +
                        "    \"additionalneeds\" : \"Breakfast\"\n" +
                        "}")
                .contentType(ContentType.JSON).post().then().log().all()
                .statusCode(200).extract().jsonPath().getInt("bookingid");


    }

    @Test(priority = 2)
    public void retrieveBooking(){

        Response response =  RestAssured.given().log().all()
                .get("https://restful-booker.herokuapp.com/booking/"+ DataStore.Booking_Id)
                .then().extract().response();


    }
    }
