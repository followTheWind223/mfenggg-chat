package com.mfenggg.deepseek.common;

import lombok.Data;

@Data
public class BaseResponse<T> {
    private Integer code;

    private String message;

    private T data;

    public static <T> BaseResponse<T> success(T data){
        BaseResponse<T> response = new BaseResponse<>();
        response.setCode(200);
        response.setMessage("success");
        response.setData(data);
        return response;
    }

    //无参数
    public static <T> BaseResponse<T> success(){
        BaseResponse<T> response = new BaseResponse<>();
        response.setCode(200);
        response.setMessage("success");
        response.setData(null);
        return response;
    }

    public static <T> BaseResponse<T> error(String message){
        BaseResponse<T> response = new BaseResponse<>();
        response.setCode(500);
        response.setMessage(message);
        response.setData(null);
        return response;
    }

    public static <T> BaseResponse<T> error(Integer code,String message){
        BaseResponse<T> response = new BaseResponse<>();
        response.setCode(code);
        response.setMessage(message);
        response.setData(null);
        return response;
    }


}
