package com.testingwithmaven;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderDemo {

    @Test(dataProvider = "loginData")
    public void loginTest(String username, String password) {
        System.out.println(username + " | " + password);
    }

    @DataProvider(name = "loginData")
    public Object[][] getData() {
        return new Object[][] {
            {"admin", "admin123"},
            {"admin", "wrongpass"},
            {"wronguser", "admin123"}
        };
    }
}