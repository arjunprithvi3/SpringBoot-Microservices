package com.example.borrowing.Mapper;

import com.example.borrowing.Dto.BorrowingDto;
import com.example.borrowing.Model.Borrowing;

public class BorrowMapper {

    public static BorrowingDto toDto(Borrowing borrowing) {
        
        BorrowingDto borrowingDto = new BorrowingDto(
            borrowing.getLoanId(),
            borrowing.getBookId(),
            borrowing.getEmployeeId(),
            borrowing.getBorrowedOn(),
            borrowing.getDueOn(),
            borrowing.getReturnedOn()
        );
        return borrowingDto;
    }

    public static Borrowing toEntity(BorrowingDto borrowingDto) {
      
        Borrowing borrowing = new Borrowing(
            borrowingDto.getLoanId(),
            borrowingDto.getBookId(),
            borrowingDto.getEmployeeId(),
            borrowingDto.getBorrowedOn(),
            borrowingDto.getDueOn(),
            borrowingDto.getReturnedOn()
        );
        
        return borrowing;
    }
    
}
