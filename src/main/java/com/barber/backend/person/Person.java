package com.barber.backend.person;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data 
@Builder 
@AllArgsConstructor 
@NoArgsConstructor 
@Entity 
public class Person {
    
    @Id 
    @GeneratedValue 
    private Long id;

    private String name;
    
    @Column (unique = true)
    private String ci;

    private long phone;
    private String email;
    
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
