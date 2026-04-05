package com.mehmethalman.libarymanagementsystem.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

@Entity
@Table(name = "members")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Members {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name", length = 150, nullable = false)
    private String fullName;

    @Column(name = "email", unique = true, nullable = false, length = 200)
    private String email;

    @Column(name = "phone", length = 20)
    private String phone;
//
    @Column(name = "registered_at", nullable = false)
    private LocalTime registeredAt;
}
