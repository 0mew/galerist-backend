package com.omerfarukyerlikaya.Gallerist.common.response;

import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

public class ErrorResponse extends BaseResponse<String>{

    public ErrorResponse( HttpStatus httpStatus , String response) {
        super(LocalDateTime.now(), httpStatus, false, response);
    }

    public static ErrorResponse failureOf(HttpStatus httpStatus,String message)
    {
        return new ErrorResponse(httpStatus ,message);
    }
}
