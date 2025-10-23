package org.example.sistemawisp.model;

import java.sql.Connection;
import java.sql.DriverManager;

public class db2 {
    public static Connection connectDB2(){

        try{

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection connect = DriverManager.getConnection("jdbc:mysql://localhost:3306/sistemawisp","root","");

            return connect;

        }catch(Exception e){e.printStackTrace();}

        return null;

    }
}
