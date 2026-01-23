package br.com.smartsight.smartflow.controller;

import br.com.smartsight.smartflow.model.Summary;
import br.com.smartsight.smartflow.model.Transaction;
import br.com.smartsight.smartflow.service.TransactionService;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;






import java.util.List;

@RestController
public class TransactionController {

    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    @PostMapping("/transactions")
    public Transaction create(@Valid @RequestBody Transaction transaction) {
        return service.add(transaction);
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
        service.deleteById(java.util.UUID.fromString(id));
    }

    @PutMapping("/transactions/{id}")
    public Transaction update(@PathVariable String id, @Valid @RequestBody Transaction transaction) {
        return service.update(java.util.UUID.fromString(id), transaction);
    }


}
