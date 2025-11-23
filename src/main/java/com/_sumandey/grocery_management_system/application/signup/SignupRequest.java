package com._sumandey.grocery_management_system.application.signup;

import lombok.Data;

@Data
public class SignupRequest {
    private String sessionId;
    private String reservationId;
    private String username;
    private String password;
    private String email;
    private String firstName;
    private String lastName;
}
