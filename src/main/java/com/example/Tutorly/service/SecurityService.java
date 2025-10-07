package com.example.Tutorly.service;

import org.springframework.stereotype.Service;

import com.example.Tutorly.service.interfaces.ISecurityService;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

@Service
public class SecurityService implements ISecurityService {

    private static byte[] stringToBytes(String originalString) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] encodedHash = digest.digest(originalString.getBytes());
            return encodedHash;
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    private static String bytesToString(byte[] hash) {
        StringBuilder hexString = new StringBuilder(2 * hash.length);
        for (int i = 0; i < hash.length; i++) {
            String hex = Integer.toHexString(0xff & hash[i]);
            if (hex.length() == 1) {
                hexString.append('0');
            }
            hexString.append(hex);
        }
        return hexString.toString();
    }

    public String hashThePassword(String password) {
        byte[] bytePassword = stringToBytes(password);
        return bytesToString(bytePassword);
    }

    public Boolean arePasswordsEqual(String inputedPassword, String hashedPassword) {
        String hashedInputedPassword = hashThePassword(inputedPassword);
        return hashedInputedPassword.equals(hashedPassword);
    }

}
