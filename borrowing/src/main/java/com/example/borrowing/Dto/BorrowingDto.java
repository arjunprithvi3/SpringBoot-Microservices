package com.example.borrowing.Dto;

import java.time.LocalDate;

import lombok.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BorrowingDto {
    
    private Long loanId;
    private Long bookId;
    private Long employeeId;
    private LocalDate borrowedOn;
    private LocalDate dueOn;
    private LocalDate returnedOn;

}
