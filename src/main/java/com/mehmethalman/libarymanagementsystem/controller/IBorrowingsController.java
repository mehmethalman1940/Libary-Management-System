package com.mehmethalman.libarymanagementsystem.controller;

import com.mehmethalman.libarymanagementsystem.dto.DtoBorrowings;
import com.mehmethalman.libarymanagementsystem.dto.DtoBorrowingsUI;
import com.mehmethalman.libarymanagementsystem.entities.RootEntity;

import java.util.List;

public interface IBorrowingsController {

    public RootEntity<List<DtoBorrowings>> getAllBorrowings();
    public RootEntity<DtoBorrowings> saveBorrowings(DtoBorrowingsUI dtoBorrowingsUI);
    public RootEntity<DtoBorrowings> getByIdBorrowings(Long id);
    public RootEntity<List<DtoBorrowings>> getByStatusBorrowed();
    public RootEntity<List<DtoBorrowings>> getMemberIdByBorrowing(Long memberId);
}
