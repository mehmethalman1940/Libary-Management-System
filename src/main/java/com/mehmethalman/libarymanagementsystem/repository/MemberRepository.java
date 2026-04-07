package com.mehmethalman.libarymanagementsystem.repository;

import com.mehmethalman.libarymanagementsystem.entities.Members;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MemberRepository  extends JpaRepository<Members, Long> {
}
