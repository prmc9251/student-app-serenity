package com.studentapp.StudentTest;

import com.studentapp.constants.EndPoints;
import com.studentapp.model.StudentPojo;
import com.studentapp.testbase.TestBase;
import io.restassured.response.Response;
import net.serenitybdd.rest.SerenityRest;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

/*
 *  Created by Jay
 */
public class StudentPutTest extends TestBase {

    @Test
    public void updateStudent() {

        List<String> courseList = new ArrayList<>();
        courseList.add("Selenium");
        courseList.add("Java");

        StudentPojo studentPojo = new StudentPojo();
        studentPojo.setFirstName("Prime");
        studentPojo.setLastName("Prime Testing");
        studentPojo.setEmail("egestas.rhoncus.Proin@massaQuisqueporttitor.org");
        studentPojo.setProgramme("Api Automation");
        studentPojo.setCourses(courseList);

        Response response = SerenityRest.given()
                .pathParam("studentID", 1)
                .header("Content-Type", "application/json")
                .when()
                .body(studentPojo)
                .put(EndPoints.UPDATE_STUDENT_BY_ID);
        response.then().log().all().statusCode(200);
    }
}