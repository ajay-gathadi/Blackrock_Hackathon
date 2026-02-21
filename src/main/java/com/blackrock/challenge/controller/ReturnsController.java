package com.blackrock.challenge.controller;

import com.blackrock.challenge.dto.ReturnsRequestDTO;
import com.blackrock.challenge.dto.ReturnsResponseDTO;
import com.blackrock.challenge.service.ReturnsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/blackrock/challenge/v1/returns")
public class ReturnsController {

    @Autowired
    private ReturnsService returnsService;

    @PostMapping("/nps")
    public ResponseEntity<ReturnsResponseDTO> calculateNpsReturns(@RequestBody ReturnsRequestDTO request) {
        ReturnsResponseDTO response = returnsService.calculateNpsReturns(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/index")
    public ResponseEntity<ReturnsResponseDTO> calculateIndexReturns(@RequestBody ReturnsRequestDTO request) {
        ReturnsResponseDTO response = returnsService.calculateIndexReturns(request);
        return ResponseEntity.ok(response);
    }
}
