package com.example.employee.Service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.employee.DTO.BookDto;

@FeignClient(name = "book", path = "/api/books")
public interface BookClient {

  @GetMapping("/{id}")
  BookDto getBookById(@PathVariable("id") Long id);
}

