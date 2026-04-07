package com.mehmethalman.libarymanagementsystem.controller;

import com.mehmethalman.libarymanagementsystem.dto.DtoBorrowings;
import com.mehmethalman.libarymanagementsystem.dto.DtoBorrowingsUI;

import java.util.List;

public interface IBorrowingsController {

    public List<DtoBorrowings> getAllBorrowings();
    public DtoBorrowings saveBorrowings(DtoBorrowingsUI dtoBorrowingsUI);
    public DtoBorrowings getByIdBorrowings(Long id);
    public List<DtoBorrowings> getByStatusBorrowed();
    public List<DtoBorrowings> getMemberIdByBorrowing(Long memberId);
}
