package com.mehmethalman.libarymanagementsystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class DtoMembers {

    private Long id;

    private String fullName;

    private String email;

    private String phone;
}
