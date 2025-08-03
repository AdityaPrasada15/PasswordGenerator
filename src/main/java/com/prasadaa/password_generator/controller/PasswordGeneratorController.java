package com.prasadaa.password_generator.controller;

import com.prasadaa.password_generator.service.PasswordGeneratorService;
import org.springframework.web.bind.annotation.*;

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
                                   @RequestParam boolean symbols){
        return passwordGeneratorService.generatePassword(length, upper, lower, numbers, symbols);
    }
}
