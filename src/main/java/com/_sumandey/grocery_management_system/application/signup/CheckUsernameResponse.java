package com._sumandey.grocery_management_system.application.signup;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CheckUsernameResponse {
    private boolean available;
}
