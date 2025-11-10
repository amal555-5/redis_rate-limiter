package com.example.rate_limiter.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RateService {

    private static final long WINDOW_DURATION = 60;
    private static final long MAX_REQUESTS = 5;

    @Autowired
    private RedisHelper redisHelper;

    public boolean isAllowed(String userId) {
        String key = "rate_limit:" + userId;
        Long currentCount = redisHelper.incrementRequestCount(key, WINDOW_DURATION);
        System.out.println("User " + userId + " -> Current count: " + currentCount);
        return currentCount <= MAX_REQUESTS;
    }
}
