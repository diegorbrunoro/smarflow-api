package br.com.smartsight.smartflow.controller;

import br.com.smartsight.smartflow.controller.dto.TransactionRequest;
import br.com.smartsight.smartflow.controller.dto.TransactionResponse;
import br.com.smartsight.smartflow.model.Summary;
import br.com.smartsight.smartflow.model.Transaction;
import br.com.smartsight.smartflow.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TransactionController {

    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    private TransactionResponse toResponse(Transaction t) {
        return new TransactionResponse(
                t.getId(),
                t.getType(),
                t.getDescription(),
                t.getAmount()
        );
    }

    @PostMapping("/transactions")
    public TransactionResponse create(@Valid @RequestBody TransactionRequest request) {
        Transaction tx = new Transaction();
        tx.setType(request.getType());
        tx.setDescription(request.getDescription());
        tx.setAmount(request.getAmount());

        Transaction saved = service.add(tx);
        return toResponse(saved);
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
    public void delete(@PathVariable Long id) {
        service.deleteById(id);
    }

    @PutMapping("/transactions/{id}")
    public Transaction update(@PathVariable Long id, @Valid @RequestBody Transaction transaction) {
        return service.update(id, transaction);
    }
}
