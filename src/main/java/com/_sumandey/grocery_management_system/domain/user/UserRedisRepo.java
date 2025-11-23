package com._sumandey.grocery_management_system.domain.user;

import org.springframework.stereotype.Repository;

@Repository
public interface UserRedisRepo {
    String getSessionIdForUsername(String username);

    boolean registerUsernameForSession(String username, String sessionId, int ttlInSec);

    void cleanUsername(String username);

    String getUsernameForSession(String sessionId);

    void registerSessionToUsername(String sessionId, String username, int ttlInSec);

    void cleanSession(String sessionId);
}
