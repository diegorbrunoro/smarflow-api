package br.com.smartsight.smartflow.controller;

import br.com.smartsight.smartflow.controller.dto.TransactionRequest;
import br.com.smartsight.smartflow.model.Summary;
import br.com.smartsight.smartflow.model.Transaction;
import br.com.smartsight.smartflow.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
public class TransactionController {

    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    @PostMapping("/transactions")
    public Transaction create(@Valid @RequestBody TransactionRequest request) {
        Transaction tx = new Transaction();
        tx.setType(request.getType());
        tx.setDescription(request.getDescription());
        tx.setAmount(request.getAmount());
        return service.add(tx);

    }

    @GetMapping("/transactions")
    public List<Transaction> list() {
        return service.list();
    }

    @GetMapping("/summary")
    public Summary summary() {
        return service.summary();
    }

    @DeleteMapping("/transactions/{id}")
    public void delete(@PathVariable String id) {
        service.deleteById(UUID.fromString(id));
    }

    @PutMapping("/transactions/{id}")
    public Transaction update(@PathVariable String id, @Valid @RequestBody Transaction transaction) {
        return service.update(UUID.fromString(id), transaction);
    }
}
