package com._sumandey.grocery_management_system.domain.user;

import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;

@Service
@RequiredArgsConstructor
public class UserDomainService {
    private final UserRedisRepo redisRepo;
    private  final UserDbRepo dbRepo;

    final int sessionDurationInSec = 300;

    public boolean blockUsernameForSession(String username, String sessionId){
        String allowedSessionId = redisRepo.getSessionIdForUsername(username);
        if (allowedSessionId != null){
            return allowedSessionId.equals(sessionId);
        }else{
            return redisRepo.registerUsernameForSession(username, sessionId, sessionDurationInSec);
        }
    }

    public UserBo signup(UserBo user, String sessionId) throws Exception {
        boolean isBlocked=blockUsernameForSession(user.getUsername(), sessionId);
        if (!isBlocked){
            throw new BadRequestException("Username Already Exists");
        }

        UserBo createdUser = dbRepo.createUser(user);
        unblockUsername(user.getUsername());

        return createdUser;
    }

    private void unblockUsername(String username){
        redisRepo.cleanUsername(username);
    }
}