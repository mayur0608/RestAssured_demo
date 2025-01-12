package DataShare;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;

public class TestModuleTwo {
    @Test(priority = 1)
    public void createBooking() {
         int Booking_Id  = RestAssured.given().log().all().baseUri("https://restful-booker.herokuapp.com/")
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

DataStoreAsMap.setValue(Constants.Booking_ID,Booking_Id);


        System.out.println("Thread ID is ---->" + Thread.currentThread().getId() +
                " created booking id-----> "+ DataStoreAsMap.getValue(Constants.Booking_ID));
    }

    @Test(priority = 2)
    public void retrieveBooking() throws InterruptedException {


        Thread.sleep(20000);

        System.out.println("Thread ID is ---->" + Thread.currentThread().getId() +
                " Retrieved booking id-----> "+ DataStoreAsMap.getValue(Constants.Booking_ID));

        int id = (int) DataStoreAsMap.getValue(Constants.Booking_ID);
        Response response =  RestAssured.given().log().all()
                .get("https://restful-booker.herokuapp.com/booking/"+ id)
                .then().extract().response();


    }
    }
