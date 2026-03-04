package com.example.payment.api.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.payment.application.usecase.TransferCommand;
import com.example.payment.application.usecase.TransferUseCase;


@RestController
@RequestMapping("/api/transfers")
public class TransferController {
    private final TransferUseCase transferUseCase;
    public TransferController(TransferUseCase transferUseCase){
        this.transferUseCase = transferUseCase;
    }

    @PostMapping()
    public ResponseEntity<String> postMethodName(@RequestBody TransferCommand command) {
        transferUseCase.execute(command);
        
        return ResponseEntity.status(HttpStatus.CREATED).body("Transfer created successfully");
    }
    
}
