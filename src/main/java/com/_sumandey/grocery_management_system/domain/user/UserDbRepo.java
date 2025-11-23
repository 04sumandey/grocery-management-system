package com._sumandey.grocery_management_system.domain.user;

import org.springframework.stereotype.Service;

@Service
public interface UserDbRepo {
    UserBo createUser(UserBo user);

    boolean usernameExists(String username);
}
