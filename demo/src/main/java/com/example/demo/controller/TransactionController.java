package com.example.demo.controller;


import com.example.demo.dto.CategorySummaryDTO;
import com.example.demo.dto.TransactionDTO;
import com.example.demo.entity.TransactionEntity;
import com.example.demo.service.TransactionService;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(path = "/transaction")

public class TransactionController {
    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping
    @CrossOrigin(origins = "http://localhost:3000")
    public ResponseEntity<TransactionDTO> createTransaction(

            @RequestBody @Validated TransactionDTO transactionDTO
            ){
        TransactionDTO createdTransaction=transactionService.createTransaction(transactionDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdTransaction);



    }

    @GetMapping(path = "/{id}")
    @CrossOrigin(origins = "http://localhost:3000",
            allowedHeaders = "*",
            allowCredentials = "true")
    public List<TransactionDTO> allTransactionOfUser(@PathVariable("id") long userId){

        return transactionService.findAllTransaction(userId);


    }

    @GetMapping(path = "/category-summary/{id}")
    @CrossOrigin(origins = "http://localhost:3000",
            allowedHeaders = "*",
            allowCredentials = "true")
    public  List<CategorySummaryDTO> getCategoryWiseSummary(@PathVariable("id") long userId){
        return transactionService.findCategoryWiseSummary(userId);


    }





}
