package com.example.TokenBucketRateLimiter.model;

public class TokenBucketModel {

    private int capacity;
    private int tokens;
    private int refillRate;
    private long lastRefillTime;


    public TokenBucketModel(int capacity, int refillRate){
     this.capacity = capacity;
     this.tokens =tokens;
     this.refillRate = refillRate;
     this.lastRefillTime=System.currentTimeMillis();
    }

    public synchronized boolean allowRequest(){
         refillRate();

         if(tokens > 0){
            tokens--;
            return true;
         }
         return false;
}

    private void refillRate() {
        long now =System.currentTimeMillis();
        long seconds = (now - lastRefillTime)/1000;
      

        if(seconds >0){
            int addedTokens = (int) (seconds * refillRate);
            tokens = Math.min(capacity,tokens + addedTokens);
            lastRefillTime = now;
        }
    }

}

