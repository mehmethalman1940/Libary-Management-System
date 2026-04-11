package com.mehmethalman.libarymanagementsystem.services.impl;

import com.mehmethalman.libarymanagementsystem.dto.DtoBorrowings;
import com.mehmethalman.libarymanagementsystem.dto.DtoBorrowingsUI;
import com.mehmethalman.libarymanagementsystem.entities.Authors;
import com.mehmethalman.libarymanagementsystem.entities.Borrowings;
import com.mehmethalman.libarymanagementsystem.entities.Members;
import com.mehmethalman.libarymanagementsystem.enums.BorrowingsStatus;
import com.mehmethalman.libarymanagementsystem.expection.BaseExpection;
import com.mehmethalman.libarymanagementsystem.expection.ErrorMessage;
import com.mehmethalman.libarymanagementsystem.expection.MessageType;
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
        if (borrowingsList.isEmpty()) {
            throw new BaseExpection(new ErrorMessage(MessageType.NO_RECORD_EXIST, "Sistemde kayıtlı bilgi bulunamadı."));
        }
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
        Borrowings borrowings = findBorrowingEntityById(id);
        DtoBorrowings dtoBorrowings = new DtoBorrowings();
        BeanUtils.copyProperties(borrowings, dtoBorrowings);
        return dtoBorrowings;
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

    private Borrowings findBorrowingEntityById(Long id) {
        return borrowingsRepository.findById(id)
                .orElseThrow(() -> new BaseExpection(new ErrorMessage(MessageType.NO_RECORD_EXIST, "Yazar ID: " + id)));
    }
}
