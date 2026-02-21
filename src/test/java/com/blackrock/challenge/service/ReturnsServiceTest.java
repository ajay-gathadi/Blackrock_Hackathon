package com.blackrock.challenge.service;

import com.blackrock.challenge.dto.FilterResponseDTO;
import com.blackrock.challenge.dto.ReturnsRequestDTO;
import com.blackrock.challenge.dto.ReturnsResponseDTO;
import com.blackrock.challenge.dto.TransactionDTO;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ReturnsServiceTest {

    @InjectMocks
    private ReturnsService returnsService;

    @Mock
    private TransactionService transactionService;

    @Test
    public void testCalculateNpsReturns() {
        ReturnsRequestDTO request = ReturnsRequestDTO.builder()
                .age(29)
                .wage(600000)
                .inflation(5.5)
                .q(Collections.emptyList())
                .p(Collections.emptyList())
                .k(Collections.emptyList())
                .transactions(Collections.emptyList())
                .build();

        when(transactionService.filterTransactions(any())).thenReturn(FilterResponseDTO.builder().valid(Collections.singletonList(TransactionDTO.builder().timestamp(LocalDateTime.now()).amount(250.0).ceiling(300.0).remanent(50.0).build())).build());

        ReturnsResponseDTO response = returnsService.calculateNpsReturns(request);

        assertEquals(250.0, response.transactionsTotalAmount());
        assertEquals(300.0, response.transactionsTotalCeiling());
    }
}
