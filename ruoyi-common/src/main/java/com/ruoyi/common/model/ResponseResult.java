//package com.ruoyi.common.model;
//
//import com.fasterxml.jackson.annotation.JsonInclude;
//
//import com.ruoyi.common.enums.IErrorInfo;
//import lombok.AllArgsConstructor;
//import lombok.Builder;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//import org.springframework.http.HttpStatus;
//
//@Data
//@AllArgsConstructor
//@NoArgsConstructor
//@Builder
//@JsonInclude
//public class ResponseResult<T> {
//
//    public static final int CODE_SUCCESS = 200;
//    public static final String MESSAGE_SUCCESS = "success";
//
//    private int code;
//
//    private String msg;
//
//    private T data;
//
//    public static <T> ResponseResult<T> success(T data) {
//        return ResponseResult.<T>builder()
//                .code(CODE_SUCCESS)
//                .msg(MESSAGE_SUCCESS)
//                .data(data)
//                .build();
//    }
//    public static <T> ResponseResult<T> success(T data, String message) {
//        return ResponseResult.<T>builder()
//                .code(CODE_SUCCESS)
//                .msg(message)
//                .data(data)
//                .build();
//    }
//    public static ResponseResult success() {
//        return ResponseResult.builder()
//                .code(CODE_SUCCESS)
//                .msg(MESSAGE_SUCCESS)
//                .build();
//    }
//
//    public static ResponseResult error() {
//        return ResponseResult.builder()
//                .code(HttpStatus.INTERNAL_SERVER_ERROR.value())
//                .msg(HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase())
//                .build();
//    }
//
//    public static ResponseResult error(String message) {
//        return ResponseResult.builder()
//                .code(400)
//                .msg(message)
//                .build();
//    }
//
//    public static ResponseResult error(int code, String message) {
//        return ResponseResult.builder()
//                .code(code)
//                .msg(message)
//                .build();
//    }
//
//    public static ResponseResult error(IErrorInfo errorInfo) {
//        return ResponseResult.builder()
//                .code(errorInfo.getErrorCode())
//                .msg(errorInfo.getErrorMsg())
//                .build();
//    }
//}
