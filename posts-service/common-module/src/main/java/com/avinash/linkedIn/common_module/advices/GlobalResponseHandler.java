package com.avinash.linkedIn.common_module.advices;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.core.MethodParameter;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;


@RestControllerAdvice
public class GlobalResponseHandler implements ResponseBodyAdvice<Object> {

    @Override
    public boolean supports(MethodParameter returnType, Class<? extends HttpMessageConverter<?>>converterType ){

        return true;               // true signifies all body response will go to convert in proper json
    }

    @Override
    public Object beforeBodyWrite(Object body, MethodParameter returnType, MediaType selectedContentType, Class selectedConverterType, ServerHttpRequest request, ServerHttpResponse response) {
        if(body instanceof ApiResponse<?>){
            return body;
        }

        if (body instanceof String) {
            response.getHeaders().setContentType(MediaType.APPLICATION_JSON);
            try {
                return new ObjectMapper()
                        .writeValueAsString(new ApiResponse<>(body));
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        return new ApiResponse<>(body);
    }


}




/**
CLIENT
  |
GET /users/1
  |
CONTROLLER
  |
SERVICE
  |
REPOSITORY
  |
DATABASE
  |
SERVICE (UserDto)
  |
CONTROLLER (returns UserDto)
  |
GlobalResponseHandler (ResponseBodyAdvice)
  |
ApiResponse<UserDto>
  |
HTTP RESPONSE (JSON)
**/


//COMBINED FLOW => ERROR+SUCCESS

/**
Client
  |
Controller
  |
Service
  |       \
  |        \__ Exception
  |              |
Repository   GlobalExceptionHandler
  |              |
Service       ApiError
  |              |
Controller   ApiResponse<ApiError>
  |              |
GlobalResponseHandler
  |
ApiResponse<T>
  |
HTTP JSON Response
**/