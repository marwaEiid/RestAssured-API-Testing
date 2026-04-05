package maps;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import payloads.MapsPayload;

import static io.restassured.RestAssured.given;
import static org.hamcrest.core.IsEqual.equalTo;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class MapsAPITest {

    // test (POST → DELETE → VERIFY)

    @BeforeClass
    public void setup() { RestAssured.baseURI = "https://rahulshettyacademy.com"; }



    @Test
    public void deletePlaceFlowTest() {

// Add Place (POST)
        String response = given()
                .queryParam("key", "qaclick123")
                .header("Content-Type", "application/json")

                .body(MapsPayload.addPlaceRequestBody())
                .when()
                .post("/maps/api/place/add/json")
                .then()
                .assertThat().statusCode(200)
                .extract().response().asString();
// Extract place_id
        JsonPath js = new JsonPath(response);
        String placeId = js.getString("place_id");


        //Delete Place
        given()
                .queryParam("key", "qaclick123")
                .header("Content-Type", "application/json")
                .body("{\n" +
                        "\"place_id\":\"" + placeId + "\"\n" +
                        "}")
                .when()
                .delete("/maps/api/place/delete/json")
                .then()
                .assertThat().statusCode(200)
                .body("status", equalTo("OK"));


        //Verify Deletion
        String getResponse = given()
                .queryParam("key", "qaclick123")
                .queryParam("place_id", placeId)
                .when()
                .get("/maps/api/place/get/json")
                .then()
                .extract().response().asString();

        //Assert Deletion
        JsonPath js2 = new JsonPath(getResponse);
        String msg = js2.getString("msg");

        assertTrue(msg.contains("failed"));
    }




//    @Test
//    public void deletePlaceTest() {
//
//
//
//    }





}
