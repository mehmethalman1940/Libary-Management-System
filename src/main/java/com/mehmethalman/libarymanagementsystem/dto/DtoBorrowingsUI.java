package com.mehmethalman.libarymanagementsystem.dto;

import com.mehmethalman.libarymanagementsystem.enums.BorrowingsStatus;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import lombok.Data;

import java.time.LocalDate;

@Data
public class DtoBorrowingsUI {
    private Long id;

    private Long bookId;

    private Long memberId;

    private LocalDate browDate;

    private LocalDate returnDate;

    private BorrowingsStatus status;
}
