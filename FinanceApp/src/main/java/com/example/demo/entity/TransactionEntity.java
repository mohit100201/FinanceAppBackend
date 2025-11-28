package com.example.demo.entity;

import com.example.demo.auth.entity.UserEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import java.time.LocalDate;

@Entity
@Table(name = "Transaction")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransactionEntity {
    @Id @GeneratedValue private Long id;
    private String title;
    private Double amount;
    private String type;
    private String category;
    private String date;
    private long userId;


}
