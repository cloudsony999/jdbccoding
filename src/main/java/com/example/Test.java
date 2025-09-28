package com.example;

import com.example.config.Helper;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class Test {

    //Create a new Table in Oracle
    void createTable() throws SQLException {
        try (Connection con = Helper.makeCon()) {
            Statement stmt = con.createStatement();
            //for select use executeQuery() for DDL & DML use executeUpdate()
            int rowsAffected = stmt.executeUpdate("CREATE TABLE business(id number primary key, name varchar(22) , constraint  fw check ((name) in ('a','b','c')))");
            IO.println("Table created!" + rowsAffected);
        }
    }
        //Create a new Table in Oracle
        void dropTable() throws SQLException {
            try (Connection con = Helper.makeCon()) {
                Statement stmt = con.createStatement();
                //for select use executeQuery() for DDL & DML use executeUpdate()
                int rowsAffected = stmt.executeUpdate("drop table business purge");
                IO.println("Table dropped !" + rowsAffected);
            }
        }
    static void main() {
        IO.println("JDBC GOING.....");
        Test test = new Test();
        try {
           test.createTable();
            //test.dropTable();
        } catch (SQLException e) {
           IO.println("SQL error: "+e.getMessage());
        }
        catch (Exception e) {
            IO.println("GENERAL error: "+e.getMessage());
        }
    }
}
