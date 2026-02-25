package com.testingwithmaven;

import org.testng.annotations.DataProvider;

public class DataProviders {

    @DataProvider(name = "dbData")
    public Object[][] getData() {
        return DBUtils.getDBData();
    }
}
