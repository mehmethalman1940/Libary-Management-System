package com.mehmethalman.libarymanagementsystem.dto;

import com.mehmethalman.libarymanagementsystem.entities.Members;
import com.mehmethalman.libarymanagementsystem.enums.BorrowingsStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@AllArgsConstructor
@Data
@NoArgsConstructor
public class DtoBorrowings {

    private Long id;

    private Long bookId;

    private Members member;

    private LocalDate browDate;

    private BorrowingsStatus status;
}
