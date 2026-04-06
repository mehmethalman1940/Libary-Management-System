package com.mehmethalman.libarymanagementsystem.dto;

import jakarta.persistence.Column;
import lombok.Data;

import java.time.LocalTime;
@Data
public class DtoMemberUI {
    private Long id;

    private String fullName;

    private String email;

    private String phone;

    private LocalTime registeredAt;
}
