package com.mehmethalman.libarymanagementsystem.services;

import com.mehmethalman.libarymanagementsystem.dto.DtoBorrowings;
import com.mehmethalman.libarymanagementsystem.dto.DtoBorrowingsUI;

import java.util.List;

public interface IBorrowingsServices {

    public List<DtoBorrowings> getAllBorrowings();
    public DtoBorrowings saveBorrowings(DtoBorrowingsUI dtoBorrowingsUI);
    public DtoBorrowings getByIdBorrowings(Long id);
    public List<DtoBorrowings> getByStatusBorrowed();//Odunc alınan ve verilmeyen kitapları listeler status değeri Borrowed olanları yani
    public List<DtoBorrowings> getMemberIdByBorrowing(Long memberId);

}
