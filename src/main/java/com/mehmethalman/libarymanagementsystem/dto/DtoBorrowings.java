package com.mehmethalman.libarymanagementsystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@AllArgsConstructor
@Data
@NoArgsConstructor
public class DtoBorrowings {

    private Long bookId;

    private Long memberId;

    private LocalDate browDate;

    private String status;
}
