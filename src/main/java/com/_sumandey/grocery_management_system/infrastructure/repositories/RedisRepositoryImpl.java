package com._sumandey.grocery_management_system.infrastructure.repositories;

import com._sumandey.grocery_management_system.domain.repository.RedisRepository;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Repository;

import java.util.concurrent.TimeUnit;

@Repository
public class RedisRepositoryImpl implements RedisRepository {

    private final StringRedisTemplate redisTemplate;

    public RedisRepositoryImpl(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    @Override
    public Boolean reserveUsername(String username, String reservationId, long expirationTime) {
        String key = "username:reserved:" + username;
        String reservationKey = "session:" + reservationId + ":reserved_username";

        Boolean wasSet = redisTemplate.opsForValue().setIfAbsent(key, reservationId, expirationTime, TimeUnit.SECONDS);
        if (wasSet != null && wasSet) {
            redisTemplate.opsForValue().set(reservationKey, username, expirationTime, TimeUnit.SECONDS);
            return true;
        }
        return false;
    }

    @Override
    public String getReservedUsername(String reservationId) {
        String reservationKey = "session:" + reservationId + ":reserved_username";
        return redisTemplate.opsForValue().get(reservationKey);
    }

    @Override
    public void deleteReservedUsername(String reservationId) {
        String username = getReservedUsername(reservationId);
        if (username != null) {
            String key = "username:reserved:" + username;
            redisTemplate.delete(key);
            String reservationKey = "session:" + reservationId + ":reserved_username";
            redisTemplate.delete(reservationKey);
        }
    }

    @Override
    public Boolean isUsernameReserved(String username) {
        String key = "username:reserved:" + username;
        return redisTemplate.hasKey(key);
    }

    @Override
    public String getReservationIdByUsername(String username) {
        String key = "username:reserved:" + username;
        return redisTemplate.opsForValue().get(key);
    }
}
