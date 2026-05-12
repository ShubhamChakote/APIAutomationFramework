package com.api.base;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.*;

public class BaseService {

    public static final String BASEURL = "https://dummyjson.com";
    RequestSpecification requestSpecification;

    public BaseService(){
        requestSpecification = given().baseUri(BASEURL);
    }

    protected Response postReq(String payload, String endpoint){
        return requestSpecification.contentType(ContentType.JSON).body(payload).post(endpoint);
    }

}
