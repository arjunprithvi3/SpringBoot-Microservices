package com.example.borrowing.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.borrowing.Model.Borrowing;

public interface BorrowRepo extends JpaRepository<Borrowing,Long>{

    
}