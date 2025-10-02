package com.bbu.bbu_payment_api.Entity.Res;

import lombok.Data;

@Data
public class AuthWeBillRes {
    public boolean success;
    public String message;
    public AuthData data;
}

