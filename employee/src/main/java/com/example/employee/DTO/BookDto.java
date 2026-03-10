package com.example.employee.DTO;

import lombok.*;
import lombok.NoArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class BookDto {

    private Long id;
    private String title;
    private String author;
    private String isbn;
    private Integer quantity;

    
}