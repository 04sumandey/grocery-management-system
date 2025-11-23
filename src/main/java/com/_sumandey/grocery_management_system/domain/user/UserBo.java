package com._sumandey.grocery_management_system.domain.user;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserBo {
    private UUID id;
    private String username;
    private String password;
    private String email;
    private String firstName;
    private String lastName;
}
