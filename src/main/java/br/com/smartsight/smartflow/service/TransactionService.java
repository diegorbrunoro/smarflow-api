package br.com.smartsight.smartflow.service;

import br.com.smartsight.smartflow.model.Summary;
import br.com.smartsight.smartflow.model.Transaction;
import br.com.smartsight.smartflow.model.TransactionType;
import br.com.smartsight.smartflow.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository repository;

    public TransactionService(TransactionRepository repository) {
        this.repository = repository;
    }

    public Transaction add(Transaction transaction) {
        // Como agora é JPA, o ID é gerado automaticamente.
        // Garantimos uma data padrão para não salvar nulo.
        if (transaction.getDate() == null) {
            transaction.setDate(LocalDate.now());
        }
        return repository.save(transaction);
    }

    public List<Transaction> list() {
        return repository.findAll();
    }

    public Summary summary() {
        BigDecimal income = BigDecimal.ZERO;
        BigDecimal expense = BigDecimal.ZERO;

        List<Transaction> transactions = repository.findAll();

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

    public boolean deleteById(Long id) {
        if (!repository.existsById(id)) {
            return false;
        }
        repository.deleteById(id);
        return true;
    }

    public Transaction update(Long id, Transaction updated) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setDescription(updated.getDescription());
                    existing.setAmount(updated.getAmount());
                    existing.setType(updated.getType());

                    // Se você não mandar date no update, mantemos a que já estava.
                    if (updated.getDate() != null) {
                        existing.setDate(updated.getDate());
                    }

                    return repository.save(existing);
                })
                .orElse(null);
    }
}
