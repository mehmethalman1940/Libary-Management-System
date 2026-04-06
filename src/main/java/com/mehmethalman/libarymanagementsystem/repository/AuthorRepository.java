package com.mehmethalman.libarymanagementsystem.repository;

import com.mehmethalman.libarymanagementsystem.entities.Authors;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AuthorRepository extends JpaRepository<Authors, Long> {

    @Query(value = "SELECT * FROM authors", nativeQuery = true)
    List<Authors> findAllAuthorsNative();
}
