package com.example.borrowing.Service;

import java.util.List;

import com.example.borrowing.Dto.BorrowingDto;

public interface BorrowService {
    
BorrowingDto create(BorrowingDto dto);

    BorrowingDto getById(Long loanId);

    List<BorrowingDto> getAll();

    BorrowingDto update(Long loanId, BorrowingDto dto);

    void delete(Long loanId);

}
