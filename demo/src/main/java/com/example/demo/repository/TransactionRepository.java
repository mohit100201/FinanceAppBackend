package com.example.demo.repository;



import com.example.demo.dto.CategorySummaryDTO;
import com.example.demo.entity.TransactionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;




public interface TransactionRepository extends JpaRepository<TransactionEntity, Long> {

    @Query("SELECT t.category AS category, t.type AS type, SUM(t.amount) AS total " +
            "FROM TransactionEntity t WHERE t.userId = :userId " +
            "GROUP BY t.category, t.type")
    List<CategorySummaryDTO> findCategoryTotalsByUserId(@Param("userId") Long userId);

}
