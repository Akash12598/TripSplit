package com.example.demo.util;

import java.util.UUID;

public class IdGenerator {

    // USER ID -> UI-A8F2K9D1
    public static String generateUserId() {
        return "UI" + UUID.randomUUID()
                .toString()
                .replace("-", "")
                .substring(0, 8)
                .toUpperCase();
    }

    // PROFILE ID -> PI-X7P4M2Q9
    public static String generateProfileId() {
        return "PI" + UUID.randomUUID()
                .toString()
                .replace("-", "")
                .substring(0, 8)
                .toUpperCase();
    }
    
    //TRIPS ID
    public static String generatedTripId()
    {
    	return "TI" + UUID.randomUUID()
    	.toString()
    	.replace("-", "")
    	.substring(0,8)
    	.toUpperCase();
    }
}