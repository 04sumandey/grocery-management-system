package com._sumandey.grocery_management_system.application.signup;

import lombok.Data;

@Data
public class CheckUsernameRequest {
    private String username;
    private String sessionId;
}
