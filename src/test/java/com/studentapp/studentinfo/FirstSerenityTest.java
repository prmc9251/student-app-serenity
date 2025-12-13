package com.studentapp.studentinfo;

import com.studentapp.constants.EndPoints;
import com.studentapp.testbase.TestBase;
import io.restassured.response.Response;
import net.serenitybdd.annotations.Manual;
import net.serenitybdd.annotations.Title;
import net.serenitybdd.rest.SerenityRest;
import org.junit.Ignore;
import org.junit.Test;

/**
 * Created by Jay
 */
//@RunWith(SerenityRunner.class)
public class FirstSerenityTest extends TestBase {

    @Test
    public void getAllStudent(){
       Response response = SerenityRest.given()
                .when()
                .get(EndPoints.GET_ALL_STUDENT);
       response.then().statusCode(200);
       response.then().log().all();
    }

    @Test
    public void thisFailingTest(){
        Response response = SerenityRest.given()
                .when()
                .get(EndPoints.GET_ALL_STUDENT);
        response.then().statusCode(201);
        response.then().log().all();
    }

    @Ignore
    @Test
    public void thisIsASkipped(){

    }

    @Manual
    @Test
    public void thisIsAManualTest(){

    }

    @Title("This test will get the information of all student")
    @Test
    public void test001(){
        Response response = SerenityRest.given()
                .when()
                .get(EndPoints.GET_ALL_STUDENT);
        response.then().statusCode(200);
        response.then().log().all();
    }

}