package com.example.rate_limiter.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class RedisHelper {
    @Autowired
    private StringRedisTemplate redisTemplate;

    public Long incrementRequestCount(String key, long windowInSeconds) {
        Long currentCount = redisTemplate.opsForValue().increment(key);

        if (currentCount != null && currentCount == 1) {
            redisTemplate.expire(key, windowInSeconds, TimeUnit.SECONDS);
        }
        return currentCount;
    }
    public Long getCurrentCount(String key) {
        String value = redisTemplate.opsForValue().get(key);
        return value == null ? 0L : Long.parseLong(value);
    }
}
