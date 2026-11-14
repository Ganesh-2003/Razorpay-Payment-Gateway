package com.main.razorpay.common.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ResourceNotFoundException extends RuntimeException{

    private String resourceName;
    private String identifierName;
}
