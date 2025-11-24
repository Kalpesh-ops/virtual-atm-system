package com.virtualatm.util;

import java.util.Base64;

/**
 * Utility class for security operations like PIN encryption.
 * 
 * @author Kalpesh Parashar
 */
public class SecurityUtils {
    public static String encryptPIN(String pin) {
        return Base64.getEncoder().encodeToString(pin.getBytes());
    }

    public static boolean validatePIN(String inputPin, String storedPin) {
        byte[] decodedBytes = Base64.getDecoder().decode(storedPin);
        String decodedStoredPin = new String(decodedBytes);
        return inputPin.equals(decodedStoredPin);
    }
}
