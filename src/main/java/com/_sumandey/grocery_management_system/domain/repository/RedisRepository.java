package com._sumandey.grocery_management_system.domain.repository;

import org.springframework.stereotype.Repository;

@Repository
public interface RedisRepository {
    Boolean reserveUsername(String username, String reservationId, long expirationTime);
    String getReservedUsername(String reservationId);
    void deleteReservedUsername(String reservationId);
    Boolean isUsernameReserved(String username);
    String getReservationIdByUsername(String username);
}
