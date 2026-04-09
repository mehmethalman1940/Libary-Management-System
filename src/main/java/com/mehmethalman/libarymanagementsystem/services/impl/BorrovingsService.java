package com.mehmethalman.libarymanagementsystem.services.impl;

import com.mehmethalman.libarymanagementsystem.dto.DtoBorrowings;
import com.mehmethalman.libarymanagementsystem.dto.DtoBorrowingsUI;
import com.mehmethalman.libarymanagementsystem.entities.Borrowings;
import com.mehmethalman.libarymanagementsystem.enums.BorrowingsStatus;
import com.mehmethalman.libarymanagementsystem.repository.BorrowingsRepository;
import com.mehmethalman.libarymanagementsystem.services.IBorrowingsServices;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class BorrovingsService implements IBorrowingsServices {

    @Autowired
    private BorrowingsRepository borrowingsRepository;

    @Override
    public List<DtoBorrowings> getAllBorrowings() {
        List<Borrowings> borrowingsList = borrowingsRepository.findAll();
        List<DtoBorrowings> dtoBorrowingsList = new ArrayList<>();
        for (Borrowings borrowings: borrowingsList){
            DtoBorrowings dtoBorrowings = new DtoBorrowings();
            BeanUtils.copyProperties(borrowings, dtoBorrowings);
            dtoBorrowingsList.add(dtoBorrowings);
        }
        return dtoBorrowingsList;
    }

    @Override
    public DtoBorrowings saveBorrowings(DtoBorrowingsUI dtoBorrowingsUI) {
        DtoBorrowings dtoBorrowings = new DtoBorrowings();
        Borrowings borrowings = new Borrowings();

        BeanUtils.copyProperties(dtoBorrowingsUI, borrowings);

        Borrowings borrowings1 = borrowingsRepository.save(borrowings);
        BeanUtils.copyProperties(borrowings1, dtoBorrowings);

        return dtoBorrowings;
    }

    @Override
    public DtoBorrowings getByIdBorrowings(Long id) {
        Optional<Borrowings> optionalBorrowings = borrowingsRepository.findById(id);
        DtoBorrowings dtoBorrowings = new DtoBorrowings();
        if (optionalBorrowings.isPresent()){
            Borrowings borrowings = optionalBorrowings.get();
            BeanUtils.copyProperties(borrowings, dtoBorrowings);
            return  dtoBorrowings;
        }
        return null;
    }

    @Override
    public List<DtoBorrowings> getByStatusBorrowed() {
        List<Borrowings> borrowedList = borrowingsRepository.findByStatus(BorrowingsStatus.BORROWED);
        List<DtoBorrowings> dtoBorrowingsList = new ArrayList<>();
        for (Borrowings borrowings:borrowedList){
            DtoBorrowings dtoBorrowings = new DtoBorrowings();
            BeanUtils.copyProperties(borrowings, dtoBorrowings);
            dtoBorrowingsList.add(dtoBorrowings);
        }
        return dtoBorrowingsList;
    }

    @Override
    public List<DtoBorrowings> getMemberIdByBorrowing(Long memberId) {//Bu metod üyenin ödünç kayıtlarını gösteriyor
        List<Borrowings> borrowingsList = borrowingsRepository.findByMember_Id(memberId);
        List<DtoBorrowings> dtoList = new ArrayList<>();
        for (Borrowings borrowings: borrowingsList){
            DtoBorrowings dtoBorrowings = new DtoBorrowings();
            BeanUtils.copyProperties(borrowings, dtoBorrowings);
            dtoList.add(dtoBorrowings);
        }
        return dtoList;
    }
}
