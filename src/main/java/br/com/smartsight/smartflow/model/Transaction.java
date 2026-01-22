package br.com.smartsight.smartflow.model;

import java.math.BigDecimal;
import java.util.UUID;


public class Transaction {

    private UUID id;
    private String description;
    private BigDecimal amount;
    private TransactionType type;


    public Transaction() {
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


}
