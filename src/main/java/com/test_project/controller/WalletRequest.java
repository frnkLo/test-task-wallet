package com.test_project.controller;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
public class WalletRequest {

    @NotNull
    private UUID valletId;

    @NotNull
    private String operationType;

    @NotNull
    private BigDecimal amount;



}
