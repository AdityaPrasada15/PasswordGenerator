package com.prasadaa.password_generator.service;

import org.springframework.stereotype.Service;

import java.security.SecureRandom;

@Service
public class PasswordGeneratorService {

    private static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWER = "abcdefghijklmnopqrstuvwxyz";
    private static final String NUMBERS = "0123456789";
    private static final String SYMBOLS = "!@#$%^&*()-_+=<>?";

    public String generatePassword(int length, boolean useUpper, boolean useLower, boolean useNumbers, boolean useSymbols) {
        StringBuilder chars = new StringBuilder();
        if(useUpper){
            chars.append(UPPER);
        }
        if(useLower){
            chars.append(LOWER);
        }
        if(useNumbers){
            chars.append(NUMBERS);
        }
        if(useSymbols){
            chars.append(SYMBOLS);
        }

        //null handling
        if(chars.isEmpty() || chars.length() == 0) {
            return "";
        }
        SecureRandom secureRandom = new SecureRandom();
        StringBuilder password = new StringBuilder();
        for(int i = 0; i < length; i++){
            int index = secureRandom.nextInt(chars.length());
            password.append(chars.charAt(index));
        }
        return password.toString();
    }
}
