package com._sumandey.grocery_management_system.infrastructure.repositories.userRepo;

import com._sumandey.grocery_management_system.domain.user.UserRedisRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Repository;

import java.util.concurrent.TimeUnit;

@RequiredArgsConstructor
@Repository
public class UserRedisRepoImpl implements UserRedisRepo {
    private final StringRedisTemplate redisTemplate;
    final String redisKeyUsername="user:username";
    final String redisKeyDelimiter = ":";
    public String getSessionIdForUsername(String username){
        String key = getKeyForUsername(username);
        return redisTemplate.opsForValue().get(key);
    }

    public boolean registerUsernameForSession(String username, String sessionId, int ttlInSec){
        String key = getKeyForUsername(username);
        Boolean wasSet = redisTemplate.opsForValue().setIfAbsent(key, sessionId, ttlInSec, TimeUnit.SECONDS);
        // redisTemplate.opsForValue().set(reservationKey, username, expirationTime, TimeUnit.SECONDS);
        return wasSet != null && wasSet;
    }

    public void cleanUsername(String username){
        String key = getKeyForUsername(username);
        redisTemplate.delete(key);
    }

    private String getKeyForUsername(String username){
        return redisKeyUsername + redisKeyDelimiter + username;
    }
}
