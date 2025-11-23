package com._sumandey.grocery_management_system.infrastructure.repositories.userRepo;

import com._sumandey.grocery_management_system.domain.user.UserBo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserDbRepoImplTest {

    private UserDbRepoImpl userDbRepo;

    @Mock
    private UserJpaRepository userJpaRepository;

    @Mock
    private UserMapper userMapper;

    @BeforeEach
    public void setUp() {
        userDbRepo = new UserDbRepoImpl(userJpaRepository, userMapper);
    }

    @Test
    public void testCreateUser() {
        UserBo userBo = new UserBo();
        userBo.setUsername("testuser");
        userBo.setEmail("test@example.com");
        userBo.setFirstName("Test");
        userBo.setLastName("User");
        userBo.setPassword("password");

        UserModel savedModel = UserModel.builder()
                .id(UUID.randomUUID())
                .username("testuser")
                .email("test@example.com")
                .firstName("Test")
                .lastName("User")
                .password("password")
                .build();

        when(userMapper.toUserModel(any(UserBo.class))).thenReturn(UserModel.builder().build());
        when(userJpaRepository.save(any(UserModel.class))).thenReturn(savedModel);
        when(userMapper.toUserBo(any(UserModel.class))).thenReturn(userBo);

        UserBo createdUser = userDbRepo.createUser(userBo);

        assertNotNull(createdUser);
        assertEquals("testuser", createdUser.getUsername());
    }
}
