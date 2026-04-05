package courses;

import io.restassured.path.json.JsonPath;
import org.testng.annotations.Test;

import static commons.Utils.rawToJson;
import static org.testng.Assert.assertEquals;
import static payloads.CoursesPayload.getCoursesDetails;

public class ComplexJson {

    @Test
            public void complexJsonTest(){
        JsonPath jsP = rawToJson(getCoursesDetails());

        // print number of courses
        int courseCount = jsP.getInt("courses.size()");
        //System.out.println("Courses details: " + courseCount);
        assertEquals(courseCount,3 , "course count doesn't match expected value");

        int purchasesAmount = jsP.getInt("dashboard.purchaseAmount");
        System.out.println("purchases" + purchasesAmount);

        // print first course title

        //String expectedCourseTitle = "Selenium Python";
        String expectedCourseTitle = "Selenium ython";
        String firstCourseTitle = jsP.getString("courses[0].title");
        //System.out.println("firstCourseTitle" + firstCourseTitle);
assertEquals(firstCourseTitle, expectedCourseTitle, "course title doesn't match expected value");


//print all course titles and their respective prices . loop through courses array
    for (int index = 0; index < courseCount; index++) {
        String courseTitle = jsP.getString("courses[" + index + "].title");
        int coursePrice = jsP.getInt("courses[" + index + "].price");
       // Object coursePrice = jsP.getString("courses[" + index + "].price"); //
        System.out.println("course title is : " + courseTitle + " and price is : " + coursePrice);

        //print no of copies sold by RPA Course
        for (int i = 0; i < courseCount; i++) {
String courseTitle2 = jsP.getString("courses[" + i + "].title");
            if (courseTitle.equals("RPA")) {
int numberOfCopies = jsP.getInt("courses[" + i + "].copies");
                System.out.println("number of RPA course copies : " + numberOfCopies);
                break;
            }
        }
    }
    }




@Test
public void verifySumOfCourses(){

    JsonPath jsP = rawToJson(getCoursesDetails());

    int courseCount = jsP.getInt("courses.size()");
    int purchaseAmount = jsP.getInt("dashboard.purchaseAmount");

    int sum = 0;

    for (int i = 0; i < courseCount; i++) {
        int price = jsP.getInt("courses[" + i + "].price");
        int copies = jsP.getInt("courses[" + i + "].copies");

        sum = sum + (price * copies);
    }

    System.out.println("Total calculated sum = " + sum);
    System.out.println("Purchase amount = " + purchaseAmount);

    assertEquals(sum, purchaseAmount, "Sum doesn't match purchase amount ❌");
}




}
