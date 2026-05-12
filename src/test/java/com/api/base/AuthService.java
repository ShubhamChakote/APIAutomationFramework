package com.api.base;

import io.restassured.response.Response;

public class AuthService extends BaseService{

    public static String BASEPATH = "/auth/";

    public Response login(String payload){
        return postReq(payload, BASEPATH+"login");
    }



}
