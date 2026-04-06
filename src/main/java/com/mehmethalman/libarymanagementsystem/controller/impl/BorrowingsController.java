package com.mehmethalman.libarymanagementsystem.controller.impl;

import com.mehmethalman.libarymanagementsystem.controller.IBorrowingsController;
import com.mehmethalman.libarymanagementsystem.dto.DtoBorrowings;
import com.mehmethalman.libarymanagementsystem.dto.DtoBorrowingsUI;
import com.mehmethalman.libarymanagementsystem.services.IBorrowingsServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/rest/api/borrowings")
public class BorrowingsController implements IBorrowingsController {

    @Autowired
    private IBorrowingsServices borrowingsServices;

    @GetMapping(path = "/list")
    @Override
    public List<DtoBorrowings> getAllBorrowings() {
        return borrowingsServices.getAllBorrowings();
    }

    @PostMapping(path = "/save")
    @Override
    public DtoBorrowings saveBorrowings(@RequestBody DtoBorrowingsUI dtoBorrowingsUI) {
        return borrowingsServices.saveBorrowings(dtoBorrowingsUI);
    }

    @GetMapping(path = "list/{id}")
    @Override
    public DtoBorrowings getByIdBorrowings(@PathVariable(name = "id") Long id) {
        return borrowingsServices.getByIdBorrowings(id);
    }

    @GetMapping(path = "/borrowedList")
    @Override
    public List<DtoBorrowings> getByStatusBorrowed() {
        return borrowingsServices.getByStatusBorrowed();
    }

    @GetMapping(path = "/memberByBorrowed/{memberId}")
    @Override
    public List<DtoBorrowings> getMemberIdByBorrowing(@PathVariable(name = "memberId") Long memberId) {
        return borrowingsServices.getMemberIdByBorrowing(memberId);
    }
}
