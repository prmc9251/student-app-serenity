package com.studentapp.StudentTest;

import com.studentapp.constants.EndPoints;
import com.studentapp.testbase.TestBase;
import io.restassured.response.Response;
import net.serenitybdd.junit.runners.SerenityRunner;
import net.serenitybdd.rest.SerenityRest;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.util.HashMap;
import java.util.Map;

/*
 *  Created by Jay
 */
@RunWith(SerenityRunner.class)
public class StudentGetTest extends TestBase {

    @Test
    public void getAllStudentsInfo() {
        Response response = SerenityRest.given()
                .when()
                .get(EndPoints.GET_ALL_STUDENT);
        response.then().log().all().statusCode(200);
    }

    @Test
    public void getSingleStudentInfo() {
        Response response = SerenityRest.given()
                .pathParam("studentID", 5)
                .when()
                .get(EndPoints.GET_SINGLE_STUDENT_BY_ID);
        response.then().log().all().statusCode(200);
    }

    @Test
    public void searchStudentWithParameter() {
        Map<String, Object> qParams = new HashMap<>();
        qParams.put("programme", "Computer Science");
        qParams.put("limit", 4);

        Response response = SerenityRest.given()
                /*.queryParam("programme", "Computer Science")
                .queryParam("limit", 4)*/
                .queryParams(qParams)
                .when()
                .get(EndPoints.GET_ALL_STUDENT);
        response.then().log().all().statusCode(200);
    }

}