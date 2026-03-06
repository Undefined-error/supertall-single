//package com.ruoyi.common.enums;
//
//
//public enum CommonErrorEnum implements IErrorInfo {
//
//    ILLEGAL_ARGUMENT(200001, "参数错误"),
//
//    REDIS_DATA_NOT_FOUND(201404, "Redis data does not exist."),
//
//
//    GET_ORGANIZATION_FAILED(210230, "Failed to get organization."),
//
//
//    SYSTEM_ERROR(600500, "system error"),
//
//    SECRET_INVALID(600100, "secret invalid"),
//
//    NO_TOKEN(600101, "token is null"),
//
//    TOKEN_EXPIRED(600102, "token is expired"),
//
//    TOKEN_INVALID(600103, "token invalid"),
//
//    SIGN_INVALID(600104, "sign invalid");
//
//    private String msg;
//
//    private int code;
//
//    CommonErrorEnum(int code, String msg) {
//        this.code = code;
//        this.msg = msg;
//    }
//
//    @Override
//    public String getErrorMsg() {
//        return this.msg;
//    }
//
//    @Override
//    public Integer getErrorCode() {
//        return this.code;
//    }
//}
