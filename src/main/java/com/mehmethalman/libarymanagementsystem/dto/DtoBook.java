package com.mehmethalman.libarymanagementsystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
@NoArgsConstructor
public class DtoBook {

    private Long id;

    private String title;

    private String isbn;

    private int publishedYear;

    private int stock;
}
