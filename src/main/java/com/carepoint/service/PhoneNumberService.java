package com.carepoint.service;

import org.springframework.stereotype.Service;

@Service
public class PhoneNumberService {
    public String normalizeIndianMobile(String input) {
        if (input == null || input.isBlank()) throw new IllegalArgumentException("Enter a valid 10-digit Indian mobile number.");
        String digits = input.replaceAll("\\D", "");
        if (digits.startsWith("91") && digits.length() == 12) digits = digits.substring(2);
        if (digits.length() != 10 || !digits.matches("[6-9][0-9]{9}"))
            throw new IllegalArgumentException("Enter a valid 10-digit Indian mobile number.");
        return "+91" + digits;
    }
}
