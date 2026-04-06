package com.mehmethalman.libarymanagementsystem.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "books")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Books {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "isbn",length = 20, unique = true, nullable = false)
    private String isbn;

    @Column(name = "publishedYear")
    private int publishedYear;

    @Column(name = "stock", nullable = false)
    private int stock = 1;

    @ManyToOne
    @JoinColumn(name = "author_id", nullable = false)
    private Authors author;
}
