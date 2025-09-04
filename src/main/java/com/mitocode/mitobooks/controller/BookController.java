package com.mitocode.mitobooks.controller;

import com.mitocode.mitobooks.model.Book;
import com.mitocode.mitobooks.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService service;

//    @GetMapping("/")
//    public Book getBook(){
//        return service.validAndReturn(1);
//    }
}
