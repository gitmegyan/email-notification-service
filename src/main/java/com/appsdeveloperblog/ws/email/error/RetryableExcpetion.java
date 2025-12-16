package com.appsdeveloperblog.ws.email.error;

public class RetryableExcpetion extends RuntimeException{

    public RetryableExcpetion(String message) {
        super(message);
    }

    public RetryableExcpetion(Throwable cause) {
        super(cause);
    }
}
