package com.example.TokenBucketRateLimiter.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.TokenBucketRateLimiter.service.RateLimiterService;

@RestController
@RequestMapping("/api")
public class RateLimiterController {
    
    @Autowired
    private RateLimiterService rateLimiterService;

    @GetMapping("/request")
    public ResponseEntity<String> handleRequest(@RequestParam String userId){

         boolean allowed = rateLimiterService.allowRequest(userId);

         if(allowed){
            return ResponseEntity.ok("Request Allowed");

         }else{
            return ResponseEntity.status(429).body("too many request");
         }
    }


}
