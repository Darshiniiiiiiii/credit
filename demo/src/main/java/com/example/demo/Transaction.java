package com.example.demo; // Change this to match your project package

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
@Data // This is from Lombok - it creates getters/setters automatically
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String cardNumber;
    private Double amount;
    private String merchant;
    private LocalDateTime timestamp;
    
    // Logic results
    private boolean isFraud;
    private String warningMessage;
}