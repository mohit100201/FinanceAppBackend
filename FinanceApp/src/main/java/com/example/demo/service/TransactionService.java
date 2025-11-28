package com.example.demo.service;

import com.example.demo.dto.CategorySummaryDTO;
import com.example.demo.dto.TransactionDTO;
import com.example.demo.entity.TransactionEntity;
import com.example.demo.repository.TransactionRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
@Service
public class TransactionService {

    private  final TransactionRepository transactionRepository;
    private  final ModelMapper modelMapper;

    public TransactionService(TransactionRepository transactionRepository, ModelMapper modelMapper) {
        this.transactionRepository = transactionRepository;
        this.modelMapper = modelMapper;
    }

    public TransactionDTO createTransaction(TransactionDTO transactionDTO) {
        TransactionEntity transactionEntity=modelMapper.map(transactionDTO,TransactionEntity.class);
        TransactionEntity returnEntity=transactionRepository.save(transactionEntity);
        return modelMapper.map(returnEntity, TransactionDTO.class);

    }

    public List<TransactionDTO> findAllTransaction(long userId) {
        List<TransactionEntity> transactionEntityList=transactionRepository.findAll();
        return transactionEntityList.stream()
                .filter(transactionEntity -> transactionEntity.getUserId()==userId)
                .map(transactionEntity -> modelMapper.map(transactionEntity,TransactionDTO.class))
                .collect(Collectors.toList());

    }

    public List<CategorySummaryDTO> findCategoryWiseSummary(long userId) {

        return transactionRepository.findCategoryTotalsByUserId(userId);

    }
}
