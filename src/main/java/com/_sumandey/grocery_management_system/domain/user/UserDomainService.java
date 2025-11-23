package com._sumandey.grocery_management_system.domain.user;

import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserDomainService {
    private final UserRedisRepo redisRepo;
    private final UserDbRepo dbRepo;

    final int sessionDurationInSec = 300;

    public boolean blockUsernameForSession(String username, String sessionId) {
        String allowedSessionId = redisRepo.getSessionIdForUsername(username);
        if (allowedSessionId != null) {
            return allowedSessionId.equals(sessionId);
        }

        if (dbRepo.usernameExists(username)) {
            return false;
        }

        String previousUsername = redisRepo.getUsernameForSession(sessionId);
        if (previousUsername != null) {
            redisRepo.cleanUsername(previousUsername);
        }

        boolean registered = redisRepo.registerUsernameForSession(username, sessionId, sessionDurationInSec);
        if (registered) {
            redisRepo.registerSessionToUsername(sessionId, username, sessionDurationInSec);
        }

        return registered;
    }

    public UserBo signup(UserBo user, String sessionId) throws Exception {
        boolean isBlocked = blockUsernameForSession(user.getUsername(), sessionId);
        if (!isBlocked) {
            throw new BadRequestException("Username Already Exists");
        }

        UserBo createdUser = dbRepo.createUser(user);
        unblockUsername(user.getUsername(), sessionId);

        return createdUser;
    }

    private void unblockUsername(String username, String sessionId) {
        redisRepo.cleanUsername(username);
        redisRepo.cleanSession(sessionId);
    }
}