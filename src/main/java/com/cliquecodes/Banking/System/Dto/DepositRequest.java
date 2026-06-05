package com.cliquecodes.Banking.System.Dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class DepositRequest {

    private String accountNumber;

    private BigDecimal amount;
}
