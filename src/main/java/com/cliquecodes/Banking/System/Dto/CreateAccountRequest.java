package com.cliquecodes.Banking.System.Dto;

import lombok.Data;

@Data
public class CreateAccountRequest {
    private Long customerId;

    private String accountNumber;
}
