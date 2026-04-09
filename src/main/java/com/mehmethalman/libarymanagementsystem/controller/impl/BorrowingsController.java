package com.mehmethalman.libarymanagementsystem.controller.impl;

import com.mehmethalman.libarymanagementsystem.controller.IBorrowingsController;
import com.mehmethalman.libarymanagementsystem.dto.DtoBorrowings;
import com.mehmethalman.libarymanagementsystem.dto.DtoBorrowingsUI;
import com.mehmethalman.libarymanagementsystem.entities.RootEntity;
import com.mehmethalman.libarymanagementsystem.services.IBorrowingsServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/rest/api/borrowings")
public class BorrowingsController extends RestBaseController implements IBorrowingsController{

    @Autowired
    private IBorrowingsServices borrowingsServices;

    @GetMapping(path = "/list")
    @Override
    public RootEntity<List<DtoBorrowings>> getAllBorrowings() {
        return ok(borrowingsServices.getAllBorrowings());
    }

    @PostMapping(path = "/save")
    @Override
    public RootEntity<DtoBorrowings> saveBorrowings(@RequestBody DtoBorrowingsUI dtoBorrowingsUI) {
        return ok(borrowingsServices.saveBorrowings(dtoBorrowingsUI));
    }

    @GetMapping(path = "list/{id}")
    @Override
    public RootEntity<DtoBorrowings> getByIdBorrowings(@PathVariable(name = "id") Long id) {
        return ok(borrowingsServices.getByIdBorrowings(id));
    }

    @GetMapping(path = "/borrowedList")
    @Override
    public RootEntity<List<DtoBorrowings>> getByStatusBorrowed() {
        return ok(borrowingsServices.getByStatusBorrowed());
    }

    @GetMapping(path = "/memberByBorrowed/{memberId}")
    @Override
    public RootEntity<List<DtoBorrowings>> getMemberIdByBorrowing(@PathVariable(name = "memberId") Long memberId) {
        return ok(borrowingsServices.getMemberIdByBorrowing(memberId));
    }
}
