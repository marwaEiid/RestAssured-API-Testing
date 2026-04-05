package serilailzation;

import io.restassured.RestAssured;
import org.testng.annotations.Test;
import pojo.maps.Location;
import pojo.maps.PlaceDetails;

import java.io.File;

import static io.restassured.RestAssured.given;
import static java.util.Arrays.asList;
import static org.hamcrest.core.IsEqual.equalTo;

public class MapApi {


    @Test
    public void testMapApi() {
        RestAssured.baseURI = "https://rahulshettyacademy.com/";

        PlaceDetails pl = new PlaceDetails();
       // List<String> types = new ArrayList<>();
        Location l = new Location();

pl.setAccuracy(50);
pl.setAddress("29,side layout, cohen 09");
pl.setLanguage("French-IN");
pl.setName("Frontline house");
pl.setPhone("(+91) 983 893 3937");
pl.setTypes(asList("shoe park", "shop"));
pl.setWebsite("https://google.com");
l.setLat(-38.383494);
l.setLng(33.427362);
pl.setLocation(l);

//Add place post request
        String addPlaceResponse = given().log().all().queryParam("key", "qaclick123")
                .header("Content-Type", "application/json")
                .body(pl)

               .when().post("maps/api/place/add/json")
                .then().assertThat().statusCode(200)
                .assertThat().body("scope", equalTo("APP"))
                .log().body()
                .extract().response().asString();

        System.out.println(addPlaceResponse);

    }



}
