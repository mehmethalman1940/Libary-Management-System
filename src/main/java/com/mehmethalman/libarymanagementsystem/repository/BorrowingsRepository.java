package com.mehmethalman.libarymanagementsystem.repository;

import com.mehmethalman.libarymanagementsystem.entities.Borrowings;
import com.mehmethalman.libarymanagementsystem.enums.BorrowingsStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BorrowingsRepository extends JpaRepository<Borrowings, Long> {
    List<Borrowings> findByStatus(BorrowingsStatus status);
    List<Borrowings> findByMember_Id(Long memberId);
}
