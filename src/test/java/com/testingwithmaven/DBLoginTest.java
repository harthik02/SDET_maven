package com.testingwithmaven;

import org.testng.annotations.Test;

public class DBLoginTest {

    @Test(dataProvider = "dbData", dataProviderClass = DataProviders.class)
    public void loginTest(String username, String password, String expected) {

        System.out.println("Running test with:");
        System.out.println(username + " | " + password + " | " + expected);
    }
}
