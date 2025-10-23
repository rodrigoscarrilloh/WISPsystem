package org.example.sistemawisp.model;

import java.sql.Connection;
import java.sql.DriverManager;

public class database {

     /* private final String base = "ico-rsystem";
    private final String url = "jdbc:mysql://localhost:3306/"+base; */

    public static Connection connectDB(){

        try{

            Class.forName("com.mysql.jdbc.Driver");

            Connection connect = DriverManager.getConnection("jdbc:mysql://localhost:3306/ico-rystem","root","");

            return connect;

        }catch(Exception e){e.printStackTrace();}

            return null;

    }
}
