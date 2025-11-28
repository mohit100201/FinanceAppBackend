package com.example.demo.service;

import com.example.demo.dto.CategoryDTO;
import com.example.demo.dto.TransactionDTO;
import com.example.demo.entity.CategoryEntity;
import com.example.demo.entity.TransactionEntity;
import com.example.demo.repository.CategoryRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryService {

    private  final CategoryRepository categoryRepository;
    private  final ModelMapper modelMapper;

    public CategoryService(CategoryRepository categoryRepository, ModelMapper modelMapper) {
        this.categoryRepository = categoryRepository;
        this.modelMapper = modelMapper;
    }

    public CategoryDTO createCategory(CategoryDTO categoryDTO) {
        CategoryEntity categoryEntity=modelMapper.map(categoryDTO,CategoryEntity.class);
        CategoryEntity returnEntity=categoryRepository.save(categoryEntity);
        return modelMapper.map(returnEntity, CategoryDTO.class);

    }


    public List<CategoryDTO> findAllCategory(long userId) {
        List<CategoryEntity> categoryEntityList=categoryRepository.findAll();
        return categoryEntityList.stream()
                .map(categoryEntity -> modelMapper.map(categoryEntity,CategoryDTO.class))
                .collect(Collectors.toList());
    }
}
