package maps;

import io.restassured.path.json.JsonPath;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.Test;
import utils.RequestBuilder;

import java.io.File;

import static io.restassured.RestAssured.*;
import static org.hamcrest.core.IsEqual.equalTo;
import static org.testng.Assert.assertEquals;
import static payloads.MapsPayload.updatePlaceRequestBody;

public class MapsRequest {

    private static final Logger log = LoggerFactory.getLogger(MapsRequest.class);
String newAddress = "10 Street of bartenders";

    @Test
    public void testMapApi(){
        File jsonfile = new File("src/test/resources/addPlace.json");
//add place post request
//String addPlaceResponse = given().log().all().queryParam("key", "qaclick123")
//        .header( "Content-Type",  "application/json")
//        .body(jsonfile)
        String addPlaceResponse = given().log().all()
                .spec(RequestBuilder.requestSpec())
                .body(jsonfile)

        // .body(addPlaceRequestBody())
        .when().post( "maps/api/place/add/json")
        //.then().assertThat().statusCode( 200)
        .then().spec(RequestBuilder.responseSpec())
        .assertThat().body("scope" , equalTo("APP"))
      //  .log().all();
        .log().body()
        .extract().response().asString();
       System.out.println(addPlaceResponse);

        //Extract place id from the response
        JsonPath js = new JsonPath(addPlaceResponse);
      String placeId =  js.getString("place_id");
        System.out.println("Place ID:" + placeId);

        //update place put request
//        given().queryParam("key", "qaclick123")
//                .header( "Content-Type",  "application/json")
        given().spec(RequestBuilder.requestSpec())
                .body(updatePlaceRequestBody(placeId, newAddress))
                .when().put("/maps/api/place/update/json")
//                .then().assertThat().statusCode( 200)
                .then().spec(RequestBuilder.responseSpec())
                .assertThat().body("msg" , equalTo("Address successfully updated"))
                .log().all();

        //Get place to verify the update
//       String getPlaceResponse = given().queryParam("key", "qaclick123")
//               .queryParam("place_id", placeId)
//               .header("Content-Type", "application/json")
        String getPlaceResponse = given().log().all()
                .spec(RequestBuilder.requestSpec())
                .queryParam("place_id", placeId)

                .when().get("/maps/api/place/get/json")

                .then().log().all().assertThat().statusCode(200)

             //  .then().assertThat().statusCode( 200)
                .body("address" , equalTo(newAddress))
                .extract().response().asString();

        System.out.println(getPlaceResponse);
js = new JsonPath(getPlaceResponse);
String actualAddress =  js.getString("address");
 assertEquals(actualAddress, newAddress , "Address does not match");



    }



}
