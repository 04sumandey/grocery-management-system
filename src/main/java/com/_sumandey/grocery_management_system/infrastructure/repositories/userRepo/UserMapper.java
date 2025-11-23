package com._sumandey.grocery_management_system.infrastructure.repositories.userRepo;

import com._sumandey.grocery_management_system.domain.user.UserBo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.stereotype.Service;

@Mapper(componentModel = "spring")
@Service
public interface UserMapper {

    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    UserModel toUserModel(UserBo userBo);

    UserBo toUserBo(UserModel userModel);
}
