package com.mehmethalman.libarymanagementsystem.repository;

import com.mehmethalman.libarymanagementsystem.entities.Authors;
import com.mehmethalman.libarymanagementsystem.entities.Books;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Books, Long> {

    List<Books> findByAuthor_Id(Long authorId);
}
