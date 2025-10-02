package com.bbu.bbu_payment_api.Configure;

import java.util.HashMap;

public class ApiResponse {
    public Object data;
    public String code;
    public String message;

    public ApiResponse(Object data, String code, String message) {
        this.data = (data==null) ? new HashMap<>() : data;
        this.code = code;
        this.message = message;
    }
}
