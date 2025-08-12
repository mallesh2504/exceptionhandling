// File: com.handleException.controller.FirstController.java

package com.handleException.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FirstController {

    @GetMapping("/welcome")
    public String welcome() {
        String s = null;
        s.length(); 
        return "Welcome!";
    }
}
