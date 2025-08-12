package com.handleException.service;

import org.springframework.stereotype.Service;

import com.handleException.handler.UserDefinedException;

@Service
public class BookService {

    public String find(String bId) {
        if (bId.equals("B101")) {
            return "450";
        } else {
            throw new UserDefinedException("No Book found with given book id");
        }
    }
}
