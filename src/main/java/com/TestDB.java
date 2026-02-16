package com;

import com.airline.utils.DBConnection;

public class TestDB {
    public static void main(String[] args) {
        System.out.println(DBConnection.getConnection());
    }
}
