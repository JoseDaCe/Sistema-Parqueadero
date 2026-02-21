
package com.parking.util;


public class GenerarHash {
    
    public static void main(String[] args) {
        String hash = PasswordUtil.hash("admin123");
        System.out.println(hash);
    }
    
}
