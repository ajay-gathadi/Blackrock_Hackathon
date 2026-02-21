package com.blackrock.challenge.controller;

import com.blackrock.challenge.dto.FilterRequestDTO;
import com.blackrock.challenge.dto.FilterResponseDTO;
import com.blackrock.challenge.dto.ParseRequestDTO;
import com.blackrock.challenge.dto.TransactionDTO;
import com.blackrock.challenge.dto.ValidatorRequestDTO;
import com.blackrock.challenge.dto.ValidatorResponseDTO;
import com.blackrock.challenge.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/blackrock/challenge/v1/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @PostMapping("/parse")
    public ResponseEntity<List<TransactionDTO>> parseTransactions(@RequestBody ParseRequestDTO request) {
        List<TransactionDTO> transactions = transactionService.parseTransactions(request.getExpenses());
        return ResponseEntity.ok(transactions);
    }

    @PostMapping("/validator")
    public ResponseEntity<ValidatorResponseDTO> validateTransactions(@RequestBody ValidatorRequestDTO request) {
        ValidatorResponseDTO response = transactionService.validateTransactions(request.getWage(), request.getTransactions());
        return ResponseEntity.ok(response);
    }

    @PostMapping("/filter")
    public ResponseEntity<FilterResponseDTO> filterTransactions(@RequestBody FilterRequestDTO request) {
        FilterResponseDTO response = transactionService.filterTransactions(request);
        return ResponseEntity.ok(response);
    }
}
