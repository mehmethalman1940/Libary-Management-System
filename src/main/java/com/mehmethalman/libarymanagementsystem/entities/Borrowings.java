package com.mehmethalman.libarymanagementsystem.entities;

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

    @Column(name = "member_id")
    @JoinColumn(name = "members.id")
    private Long memberId;

    @Column(name = "borrow_date", nullable = false)
    private LocalDate browDate;

    @Column(name = "return_date")
    private LocalDate returnDate;

    @Column(name = "status",nullable = false, length = 20)
    private String status;

    @ManyToOne
    @JoinColumn(name = "books_id") // Veri tabanında oluşacak sütun adı
    private Books books;


}
