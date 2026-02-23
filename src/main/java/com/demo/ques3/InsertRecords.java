package com.demo.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertRecords {
    static void main(String[] args) {
        String insertStu="insert into Student(stuId,stuName,marks) values (?,?,?)";
        try(
                Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3307/training","root","root");
                PreparedStatement pst=con.prepareStatement(insertStu);
        ){

            pst.setInt(1,1);
            pst.setString(2,"Aryak");
            pst.setInt(3,81);
            pst.addBatch();

            pst.setInt(1,2);
            pst.setString(2,"Ishani");
            pst.setInt(3,82);
            pst.addBatch();

            pst.setInt(1,3);
            pst.setString(2,"Shrimeera");
            pst.setInt(3,83);
            pst.addBatch();

            pst.setInt(1,4);
            pst.setString(2,"Dikshant");
            pst.setInt(3,84);
            pst.addBatch();

            pst.setInt(1,5);
            pst.setString(2,"Nikita");
            pst.setInt(3,85);
            pst.addBatch();


            con.setAutoCommit(false);
            try{
                pst.executeBatch();
                con.commit();
            }catch (SQLException s){
                con.rollback();
                con.setAutoCommit(true);
                s.printStackTrace();
            }

        }catch (SQLException e){
            e.printStackTrace();
        }
    }
}
