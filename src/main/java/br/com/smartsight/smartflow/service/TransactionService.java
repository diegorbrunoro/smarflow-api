package br.com.smartsight.smartflow.service;

import br.com.smartsight.smartflow.model.Transaction;
import org.springframework.stereotype.Service;
import br.com.smartsight.smartflow.model.Summary;
import br.com.smartsight.smartflow.model.TransactionType;

import java.math.BigDecimal;


import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class TransactionService {

    private final List<Transaction> transactions = new ArrayList<>();

    public Transaction add(Transaction transaction) {
        transaction.setId(UUID.randomUUID());
        transactions.add(transaction);
        return transaction;
    }

    public List<Transaction> list() {
        return transactions;
    }
    public Summary summary() {
        BigDecimal income = BigDecimal.ZERO;
        BigDecimal expense = BigDecimal.ZERO;

        for (Transaction t : transactions) {
            if (t.getType() == TransactionType.INCOME) {
                income = income.add(t.getAmount());
            } else if (t.getType() == TransactionType.EXPENSE) {
                expense = expense.add(t.getAmount());
            }
        }

        Summary s = new Summary();
        s.setTotalIncome(income);
        s.setTotalExpense(expense);
        s.setBalance(income.subtract(expense));

        return s;
    }

    public boolean deleteById(UUID id) {
        return transactions.removeIf(t -> t.getId().equals(id));
    }

    public Transaction update(UUID id, Transaction updated) {
        for (Transaction t : transactions) {
            if (t.getId().equals(id)) {
                t.setDescription(updated.getDescription());
                t.setAmount(updated.getAmount());
                t.setType(updated.getType());
                return t;
            }
        }
        return null;
    }


}
