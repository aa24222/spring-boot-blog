package com.sivalabs.blog.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class GenerateHash {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String hash = encoder.encode("password123");
        System.out.println("Hash for 'password123':");
        System.out.println(hash);
        System.out.println("\nUse this in SQL:");
        System.out.println("UPDATE users SET password = '" + hash + "' WHERE email = 'admin@blog.com';");
    }
}