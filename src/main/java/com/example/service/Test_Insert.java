package com.example.service;

import com.example.config.Helper;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
public class Test_Insert {

    //Create a new Table in Oracle
    void insertTable(int id,String name) throws SQLException {
        try (Connection con = Helper.makeCon()) {
            con.setAutoCommit(false);//default value is TRUE . So Auto-Commit is ON.
            PreparedStatement ps=con.prepareStatement("insert into business values(?,?)");
            ps.setInt(1,id);
            ps.setString(2,name);
            int rowsAffected=ps.executeUpdate();
            IO.println("Inserted records affected: "+rowsAffected);
            con.commit();
           // con.rollback();
        }
    }

    //Create a new Table in Oracle
    void updateTable(String name,int id) throws SQLException {
        try (Connection con = Helper.makeCon()) {
            con.setAutoCommit(false);//default value is TRUE . So Auto-Commit is ON.
            PreparedStatement ps=con.prepareStatement("update business set id=? where name=? ");
            ps.setInt(1,id);
            ps.setString(2,name);
            int rowsAffected=ps.executeUpdate();
            IO.println("Updated records affected: "+rowsAffected);
            con.commit();
            // con.rollback();
        }
    }
    //Create a new Table in Oracle
    void deleteTable(int id) throws SQLException {
        try (Connection con = Helper.makeCon()) {
            con.setAutoCommit(false);//default value is TRUE . So Auto-Commit is ON.
            PreparedStatement ps=con.prepareStatement("delete from business where id=? ");
            ps.setInt(1,id);
            int rowsAffected=ps.executeUpdate();
            IO.println("deleted records affected: "+rowsAffected);
            con.commit();
            // con.rollback();
        }
    }
    static void main() {
        IO.println("JDBC GOING.....");
        Test_Insert test = new Test_Insert();
        try {
         // test.updateTable("a",999);
            //test.dropTable();
            test.deleteTable(999);
        } catch (SQLException e) {
           IO.println("SQL error: "+e.getMessage());
        }
        catch (Exception e) {
            IO.println("GENERAL error: "+e.getMessage());
        }
    }
}
