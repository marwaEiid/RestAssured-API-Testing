package deserialisations;

import commons.Utils;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pojo.instructorCourses.Instructor;

import static io.restassured.RestAssured.given;

public class GetCourses {

    //private String accessToken;

    @BeforeMethod
    public void beforeMethod() {
        RestAssured.baseURI = "https://rahulshettyacademy.com/";
    }

    @Test
    public String GenerateToken() {
        String response = given().formParams(
                        "client_id","692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com",
                        "client_secret","erZOWM9g3UtwNRj340YYaK_W",
                        "grant_type","client_credentials",
                        "scope","trust")
                        //"audience:https://rahulshettyacademy.com/"

                .when().post("oauthapi/oauth2/resourceOwner/token")
                .then().assertThat().statusCode(200)
                .extract().response().asString();

        JsonPath js = Utils.rawToJson(response);
String accessToken = js.getString("access_token");
        //System.out.println("accessToken: " + accessToken);
        return accessToken;
    }

@Test
    public void GetCoursesDetails() {
    Instructor response =   given().queryParam("access_token", GenerateToken())
                .when().get("oauthapi/getCourseDetails")
            .then().assertThat().statusCode(401)
            .log().all()
                .extract().response().as(Instructor.class);
    System.out.println(response.getCourses().getWebAutomation().get(0).getCourseTitle());
    System.out.println(response.getCourses().getWebAutomation().get(0).getPrice());
int numderCourses = response.getCourses().getApi().size();
System.out.println("Numder Of API Courses is" +numderCourses);

for (int i=0; i< numderCourses;i++) {
String title = response.getCourses().getApi().get(i).getCourseTitle();

String price = response.getCourses().getApi().get(i).getPrice();
if (title.equals("SoapUI Webservices testing")) {
    Assert.assertTrue(price.equals("40"));
    //    Assert.assertTrue(price.equals("50"));
    break;
}
}



}
}













