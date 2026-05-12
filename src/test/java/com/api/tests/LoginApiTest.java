package com.api.tests;

import static io.restassured.RestAssured.*;

import com.api.base.AuthService;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginApiTest {

    @Test(description = "Verify login api working as expected")
    void loginTest(){

        AuthService authService = new AuthService();
        Response res = authService.login("  { \"username\" : \"emilys\" , \"password\" : \"emilyspass\" }  ");
        System.out.println(res.prettyPrint());


    }

}
