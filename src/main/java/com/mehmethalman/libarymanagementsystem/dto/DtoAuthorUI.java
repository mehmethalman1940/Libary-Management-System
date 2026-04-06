package com.mehmethalman.libarymanagementsystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DtoAuthorUI {

    private Long id;

    private String firstName;

    private String lastName;

    private int birthYear;

    private String nationality;

}
