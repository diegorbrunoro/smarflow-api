package br.com.smartsight.smartflow.controller.dto;

import br.com.smartsight.smartflow.model.TransactionType;

import java.math.BigDecimal;
import java.util.UUID;

public class TransactionResponse {

    private UUID id;
    private TransactionType type;
    private String description;
    private BigDecimal amount;

    public TransactionResponse() {}

    public TransactionResponse(UUID id, TransactionType type, String description, BigDecimal amount) {
        this.id = id;
        this.type = type;
        this.description = description;
        this.amount = amount;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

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
