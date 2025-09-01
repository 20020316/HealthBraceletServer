package com.example.healthbraceletserver.Security;

import java.security.*;
import java.util.*;

public class Encrypt {
    public static String encryptPass(String password) throws NoSuchAlgorithmException {
        byte[] hashData = password.getBytes();
        MessageDigest md = null;
        md = MessageDigest.getInstance("SHA-256");
        byte[] digested = md.digest(hashData);
        String passwd = Base64.getEncoder().encodeToString(digested);
        return passwd;
    }


}

