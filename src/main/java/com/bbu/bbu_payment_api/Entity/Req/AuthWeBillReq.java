package com.bbu.bbu_payment_api.Entity.Req;

public class AuthWeBillReq {
    public String client_id;
    public String client_secret;

    public AuthWeBillReq(String client_id, String client_secret) {
        this.client_id = client_id;
        this.client_secret = client_secret;
    }
}
