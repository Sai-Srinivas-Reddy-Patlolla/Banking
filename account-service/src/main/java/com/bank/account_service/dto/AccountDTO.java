package com.bank.account_service.dto;

import lombok.Data;
import jakarta.validation.constraints.*;

@Data
public class AccountDTO {

    @NotBlank(message = "Name is required")
    private String name;

    @NotNull(message = "Balance is required")
    @PositiveOrZero(message = "Balance must be >= 0")
    private Double balance;
}
