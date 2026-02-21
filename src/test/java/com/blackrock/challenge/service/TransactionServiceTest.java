package com.blackrock.challenge.service;

import com.blackrock.challenge.dto.ExpenseDTO;
import com.blackrock.challenge.dto.TransactionDTO;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
public class TransactionServiceTest {

    @InjectMocks
    private TransactionService transactionService;

    @Test
    public void testParseTransactions() {
        ExpenseDTO expense = new ExpenseDTO();
        expense.setTimestamp(LocalDateTime.now());
        expense.setAmount(1519.0);

        List<TransactionDTO> transactions = transactionService.parseTransactions(Collections.singletonList(expense));

        assertEquals(1, transactions.size());
        TransactionDTO transaction = transactions.get(0);
        assertEquals(1519.0, transaction.getAmount());
        assertEquals(1600.0, transaction.getCeiling());
        assertEquals(81.0, transaction.getRemanent());
    }
}
