// File: com.handleException.controller.SecondController.java

package com.handleException.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SecondController {

    @GetMapping("/exception")
    public String welcome() {
        int a=0;
        int j=10/a;
        return "Exception!";
    }
}
