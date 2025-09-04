package com.worldappli.reservation_billet.security;

import java.util.UUID;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class HashTest {
	
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String hashed = encoder.encode("123456");
        System.out.println(hashed);
        String codeBillet = UUID.randomUUID().toString().replace("-", "").substring(0, 10);
        System.out.println("mon code "+codeBillet);
    }

}
