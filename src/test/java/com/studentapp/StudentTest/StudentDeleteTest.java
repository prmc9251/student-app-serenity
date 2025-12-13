package com.studentapp.StudentTest;

import com.studentapp.constants.EndPoints;
import com.studentapp.testbase.TestBase;
import io.restassured.response.Response;
import net.serenitybdd.rest.SerenityRest;
import org.junit.Test;

/*
 *  Created by Jay
 */
public class StudentDeleteTest extends TestBase {

    @Test
    public void deleteTheStudent(){
        Response response = SerenityRest.given()
                .pathParam("studentID", 1)
                .when()
                .delete(EndPoints.DELETE_STUDENT_BY_ID);
        response.then().log().all().statusCode(204);
    }

}
