package com.mehmethalman.libarymanagementsystem.entities;

import com.mehmethalman.libarymanagementsystem.enums.BorrowingsStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "borrowings")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Borrowings {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "book_id")
    @JoinColumn(name = "books.id")
    private Long bookId;

    @ManyToOne
    @JoinColumn(name = "member_id")
    private Members member;

    @Column(name = "borrow_date", nullable = false)
    private LocalDate browDate;

    @Column(name = "return_date")
    private LocalDate returnDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private BorrowingsStatus status;

    @ManyToOne
    @JoinColumn(name = "books_id")
    private Books books;


}
