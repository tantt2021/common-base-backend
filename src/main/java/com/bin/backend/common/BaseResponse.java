package com.bin.backend.common;

import com.bin.backend.exception.ErrorCode;
import lombok.Data;

import java.io.Serializable;

/**
 * @Author: tantingjia
 * @Date: 2025/1/23 22:04
 **/
@Data
public class BaseResponse<T> implements Serializable {

    private int code;

    private T data;

    private String message;

    public BaseResponse(int code, T data, String message) {
        this.code = code;
        this.data = data;
        this.message = message;
    }

    public BaseResponse(int code, T data) {
        this(code, data, "");
    }

    public BaseResponse(ErrorCode errorCode) {
        this(errorCode.getCode(), null, errorCode.getMessage());
    }
}

