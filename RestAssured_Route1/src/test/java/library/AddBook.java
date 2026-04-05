package library;

import commons.Utils;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static library.LibraryPayloads.addBookRequestBody;

public class AddBook {


    @Test (dataProvider = "bookData")
//    @Test (dataProvider = "getBookData")

    public void addBookRequest(String courseName, String aisle) {
        RestAssured.baseURI = "https://rahulshettyacademy.com/";
        String response =  given().log().all()
                //.body(addBookRequestBody( "RestAssured based on Java" , "789"))
               // .body(addBookRequestBody( "RestAssured based on Java" , "123"))
                .body(addBookRequestBody(courseName , aisle))

                .when().post("Library/Addbook.php")
                .then().assertThat().statusCode(200)
      //  .log().all();
                //.log().body();
                 .log().all().extract().response().asString();

        JsonPath jsP = Utils.rawToJson(response);

        String bookId = jsP.getString("ID");

        System.out.println("Book ID: " + bookId);
    }

@DataProvider(name = "bookData")
//@DataProvider

//    public Object[][] getBookData(String bookId, String isbn, String aisle){
    public Object[][] getBookData(){
        return new Object[][]{
                {"java","012"},
                {"python","013"},
                {"C#","014"},
                {"js","015"}
        };
}











}
