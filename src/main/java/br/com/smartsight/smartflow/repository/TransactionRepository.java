package br.com.smartsight.smartflow.repository;

import br.com.smartsight.smartflow.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
}
