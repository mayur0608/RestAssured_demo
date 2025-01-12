package RequestSpecifications;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.specification.ResponseSpecification;
import org.hamcrest.Matchers;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class BookingWithResponseSpec {


    ResponseSpecification responseSpecification;
@BeforeClass
    public void setUpExpectations()
    {

        responseSpecification= RestAssured.expect();
        responseSpecification .contentType(ContentType.JSON)
            .statusCode(200)
            .time(Matchers.lessThan(5000L));
    }
    @Test
    public void createBooking()
    {
        RestAssured.given().log().all().baseUri("https://restful-booker.herokuapp.com/")
                .basePath("booking").body("{\"firstname\" : \"Jim\",\n" +
                "    \"lastname\" : \"Brown\",\n" +
                "    \"totalprice\" : 111,\n" +
                "    \"depositpaid\" : true,\n" +
                "    \"bookingdates\" : {\n" +
                "        \"checkin\" : \"2018-01-01\",\n" +
                "        \"checkout\" : \"2019-01-01\"\n" +
                "    },\n" +
                "    \"additionalneeds\" : \"Breakfast\"\n" +
                "}").contentType(ContentType.JSON).post()
                .then()
                .log()
                .all().spec(responseSpecification);

    }


}
