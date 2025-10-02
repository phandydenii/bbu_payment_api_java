package com.bbu.bbu_payment_api.Entity.Res;

import lombok.Data;

@Data
public class AuthData {
    public String access_token;
    public String token_type;
    public int expires_in;
}
