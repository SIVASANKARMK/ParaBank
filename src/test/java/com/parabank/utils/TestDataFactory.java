package com.parabank.utils;

import java.util.UUID;

public final class TestDataFactory {
    private TestDataFactory() {
    }

    public static CustomerData uniqueCustomer() {
        String uniqueValue = UUID.randomUUID().toString().replace("-", "").substring(0, 12);
        String username = "pb_user_" + uniqueValue;
        String password = "Pw_" + uniqueValue;
        return new CustomerData(
                "Test",
                "User",
                "100 Automation Ave",
                "Austin",
                "TX",
                "73301",
                "5125550100",
                uniqueValue.substring(0, 9),
                username,
                password
        );
    }
}
