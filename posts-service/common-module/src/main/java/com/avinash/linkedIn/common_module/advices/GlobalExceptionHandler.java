package com.avinash.linkedIn.common_module.advices;

import com.avinash.linkedIn.common_module.exception.BaseException;
import com.avinash.linkedIn.common_module.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.stream.Collectors;

@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {

    private final ErrorCodeProperties errorCodeProperties;

    //After apiError and customExcepion(after ApiResponse)
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<?>> handleResourseNotFound(ResourceNotFoundException exception)
    {
        ErrorCodeConfig config =
                errorCodeProperties.getCodes().get(exception.getErrorCode());

        ApiError apiError = ApiError.builder()
                .message(config.getMessage())
                .status(HttpStatus.valueOf(config.getStatus()))
                .build();

        return new ResponseEntity<>(
                new ApiResponse<>(apiError),
                HttpStatus.valueOf(config.getStatus())
        );
    }




    @ExceptionHandler(BaseException.class)
    public ResponseEntity<ApiResponse<?>> handleBaseException(BaseException exception) {

        ErrorCodeConfig config =
                errorCodeProperties.getCodes().get(exception.getErrorCode());

        String errorCode = exception.getErrorCode();

        if (config == null) {
            config = new ErrorCodeConfig();
            config.setMessage("Unknown error");
            config.setStatus(500);
        }

        ApiError apiError = ApiError.builder()
                .message(config.getMessage())
                .error_code(errorCode)
                .status(HttpStatus.valueOf(config.getStatus()))
                .build();

        return new ResponseEntity<>(
                new ApiResponse<>(apiError),
                HttpStatus.valueOf(config.getStatus())
        );
    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<?>> handleInternalServerError(Exception exception)           // => Here we are returning ErrorResponse as instance of ApiResponse.
    {

        ApiError apiError = ApiError.builder()
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .message(exception.getMessage())
                .build();


        return  buildErrorResponseEntity(apiError);
    }



//    Controller
//   |
//           |---- success ----> GlobalResponseHandler ----> ApiResponse
//   |
//           |---- exception --> GlobalExceptionHandler ---> ApiError -> ApiResponse












//listing all errors in an array, all errors come in single array

//    @ExceptionHandler(MethodArgumentNotValidException.class)
//    public ResponseEntity<ApiError> handleInputValidationError(MethodArgumentNotValidException exception)
//    {
//
//        List<String> errors = exception
//                .getBindingResult()
//                .getAllErrors()
//                .stream()
//                .map(error -> error.getDefaultMessage())
//                .collect(Collectors.toList());
//
//        ApiError apiError = ApiError.builder()
//                .status(HttpStatus.BAD_REQUEST)
//                .message(errors.toString())
//                .build();
//
//
//        return new ResponseEntity<>(apiError, HttpStatus.BAD_REQUEST);
//    }






    //listing all errors in an array, all errors come in different  array
//    @ExceptionHandler(MethodArgumentNotValidException.class)
//    public ResponseEntity<ApiError> handleInputValidationError(MethodArgumentNotValidException exception)
//    {
//
//        List<String> errors = exception
//                .getBindingResult()
//                .getAllErrors()
//                .stream()
//                .map(error -> error.getDefaultMessage())
//                .collect(Collectors.toList());
//
//        ApiError apiError = ApiError.builder()
//                .status(HttpStatus.BAD_REQUEST)
//                .message("Input validation failed")
//                .subErrors(errors)
//                .build();
//
//
//        return new ResponseEntity<>(apiError, HttpStatus.BAD_REQUEST);
//    }




    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<?>> handleInputValidationError(MethodArgumentNotValidException exception)
    {

        List<String> errors = exception
                .getBindingResult()
                .getAllErrors()
                .stream()
                .map(error -> error.getDefaultMessage())
                .collect(Collectors.toList());

        ApiError apiError = ApiError.builder()
                .status(HttpStatus.BAD_REQUEST)
                .message("Input validation failed")
                .subErrors(errors)
                .build();


        return buildErrorResponseEntity(apiError);
    }




    private ResponseEntity<ApiResponse<?>> buildErrorResponseEntity(ApiError apiError) {

        return new ResponseEntity<>(new ApiResponse<>(apiError),apiError.getStatus());
    }



}
