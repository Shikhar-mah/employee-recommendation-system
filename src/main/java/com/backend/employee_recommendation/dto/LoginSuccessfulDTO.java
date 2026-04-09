package com.backend.employee_recommendation.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginSuccessfulDTO {
    String token;
    String expiration_time = "1 Hour";

    LoginSuccessfulDTO(String token){
        this.token = token;
        expiration_time = "1 Hour";
    }

}
