package com.testingwithmaven;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DBUtils {

    public static Object[][] getDBData() {

        List<Object[]> records = new ArrayList<>();

        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/Employee_db",
                    "root",
                    "Harthik@2002");

            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM userss");

            while(rs.next()) {
                records.add(new Object[]{
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("expected")
                });
            }

            con.close();

        } catch(Exception e) {
            e.printStackTrace();
        }

        Object[][] data = new Object[records.size()][3];

        for(int i=0;i<records.size();i++)
            data[i] = records.get(i);

        return data;
    }
}
