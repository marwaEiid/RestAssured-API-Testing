package utils;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class RequestBuilder {


    public static RequestSpecification requestSpec() {
        return new RequestSpecBuilder()
                .setBaseUri("https://rahulshettyacademy.com")
                .addQueryParam("key", "qaclick123")
                .addHeader("Content-Type", "application/json")
                .build();

    }


    public static ResponseSpecification responseSpec() {
        return new ResponseSpecBuilder()
                .expectStatusCode(200)
                .build();
    }



//    public static ResponseSpecification responseSpec() {
//        return new ResponseSpecBuilder()
//                .setBaseUri("https://rahulshettyacademy.com")
//                .addQueryParam("key", "qaclick123")
//                .addQueryParam("place_id", placeId)
//                .addHeader("Content-Type", "application/json")
//                .build();
//                // given().queryParam("key", "qaclick123")
//        //               .queryParam("place_id", placeId)
//        //               .header("Content-Type", "application/json")
//    }


}
