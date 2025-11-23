package com._sumandey.grocery_management_system.infrastructure.repositories.userRepo;

import com._sumandey.grocery_management_system.domain.user.UserBo;
import com._sumandey.grocery_management_system.domain.user.UserDbRepo;
import org.springframework.stereotype.Service;

@Service
public class UserDbRepoImpl implements UserDbRepo {

    private final UserJpaRepository userJpaRepository;
    private final UserMapper userMapper;

    public UserDbRepoImpl(UserJpaRepository userJpaRepository, UserMapper userMapper) {
        this.userJpaRepository = userJpaRepository;
        this.userMapper = userMapper;
    }

    @Override
    public UserBo createUser(UserBo user) {
        UserModel userModel = userMapper.toUserModel(user);
        UserModel savedUser = userJpaRepository.save(userModel);
        return userMapper.toUserBo(savedUser);
    }

    @Override
    public boolean usernameExists(String username) {
        return userJpaRepository.existsByUsername(username);
    }
}
