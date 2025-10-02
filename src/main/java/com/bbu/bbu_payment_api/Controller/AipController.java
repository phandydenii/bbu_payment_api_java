package com.bbu.bbu_payment_api.Controller;

import com.bbu.bbu_payment_api.Configure.ApiResponse;
import com.bbu.bbu_payment_api.Entity.Req.AuthWeBillReq;
import com.bbu.bbu_payment_api.Entity.Res.AuthWeBillRes;
import com.bbu.bbu_payment_api.Service.ApiService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/bbu/app-pay/v1/api")
@Tag(name = "Auth WeBill", description = "Degrees API endpoints")
@SecurityRequirement(name = "bearerAuth")
public class AipController {
    private final ApiService apiService;

    public AipController(ApiService apiService) {
        this.apiService = apiService;
    }


    @PostMapping("/auth")
    @Operation(summary = "Save degree", description = "Creates a new degree")
    public ResponseEntity<?> Auth(@RequestBody AuthWeBillReq degree) {
        if (degree == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(
                    null,
                    "400",
                    "Degrees name required"
            ));
        }

        AuthWeBillRes data = apiService.isAuthenticate(degree);
        return ResponseEntity.ok(new ApiResponse(
                data.getData(),
                "200",
                "Succeeded"
        ));
    }
}
