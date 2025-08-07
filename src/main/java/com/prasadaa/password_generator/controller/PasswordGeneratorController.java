package com.prasadaa.password_generator.controller;

import com.prasadaa.password_generator.service.PasswordGeneratorService;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("api/password")
@CrossOrigin
public class PasswordGeneratorController {
    private final PasswordGeneratorService passwordGeneratorService;

    public PasswordGeneratorController(PasswordGeneratorService passwordGeneratorService) {
        this.passwordGeneratorService = passwordGeneratorService;
    }

    @GetMapping("/generate")
    public String generatePassword(@RequestParam int length,
                                   @RequestParam boolean upper,
                                   @RequestParam boolean lower,
                                   @RequestParam boolean numbers,
                                   @RequestParam boolean symbols,
                                   HttpSession httpSession ){
        String password = passwordGeneratorService.generatePassword(length, upper, lower, numbers, symbols);

        //get the created passwords in the list -- to be shown in the history
        List<String> history = (List<String>) httpSession.getAttribute("history");
        if(history == null){
            history = new ArrayList<>();
        }
        //add the new password to the list also
        history.add(0, password);
        if(history.size() > 5){
            history = history.subList(0, 5);
        }
        httpSession.setAttribute("history", history);
        return password;
    }
    @GetMapping("/history")
    public List<String > getHistory(HttpSession session){
        List<String> history = (List<String>) session.getAttribute("history");
        return history != null ? history : new ArrayList<>();
    }
}
