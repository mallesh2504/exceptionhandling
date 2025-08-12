package com.handleException.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.handleException.service.BookService;

@RestController
public class BookIdController {

    @Autowired
    BookService bookService;

    @GetMapping("/bookid/{bId}") 
    public String find(@PathVariable("bId") String bId) {
        return bookService.find(bId);
    }
}
