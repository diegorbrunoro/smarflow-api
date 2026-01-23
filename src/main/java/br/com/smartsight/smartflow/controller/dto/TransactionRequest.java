package br.com.smartsight.smartflow.controller.dto;


import br.com.smartsight.smartflow.model.TransactionType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public class TransactionRequest {

    @NotNull(message = "não deve ser nulo")
    private TransactionType type;

    @NotBlank(message = "não deve estar em branco")
    private String description;

    @NotNull(message = "não deve ser nulo")
    @Positive(message = "deve ser maior que 0")
    private BigDecimal amount;

    public TransactionType getType() {
        return type;
    }

    public void setType(TransactionType type) {
        this.type = type;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}
