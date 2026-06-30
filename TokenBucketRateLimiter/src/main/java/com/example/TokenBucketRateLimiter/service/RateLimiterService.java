package com.example.TokenBucketRateLimiter.service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

import com.example.TokenBucketRateLimiter.model.TokenBucketModel;

@Service
public class RateLimiterService {
    
    private final Map<String, TokenBucketModel> userBuckets = new ConcurrentHashMap<>();

     public boolean allowRequest(String userId){
        TokenBucketModel bucket = userBuckets.computeIfAbsent(userId,id ->
            new TokenBucketModel(5, 1) //5 CAPACITY, 1 TOKEN/SEC
        );
         return bucket.allowRequest();
     }


}
