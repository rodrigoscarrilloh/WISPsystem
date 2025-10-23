package org.example.sistemawisp.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class sqlUsuario extends database{

    public boolean registrar(usuario usr){
        PreparedStatement pst = null;

        try{
            Connection con = connectDB();

            String sql = "INSERT INTO usuarios(usuario,passwd,nombre,correo,pregunta,respuesta,idtipo) VALUES (?,?,?,?,?,?,?)";
            pst = con.prepareStatement(sql);
            pst.setString(1,usr.getUsuario());
            pst.setString(2,usr.getPassword());
            pst.setString(3,usr.getNombre());
            pst.setString(4,usr.getCorreo());
            pst.setString(5,usr.getPregunta());
            pst.setString(6,usr.getRespuesta());
            pst.setInt(7,usr.getIdTipo());
            pst.execute();
            return true;

        }catch (SQLException e){
            return false;

        }

    }

    public int existencias(String usuario){
        PreparedStatement pst = null;
        ResultSet rs = null;
        Connection con = connectDB();

        String sql = "select count(idUser) from usuarios where usuario = ?";
        try {
            pst = con.prepareStatement(sql);
            pst.setString(1,usuario);
            rs = pst.executeQuery();

            if(rs.next()){
                return rs.getInt(1);
            }

            return 1;
        } catch (SQLException e) {
            throw new RuntimeException(e);

        }

    }

    public boolean esEmail(String correo){

        Pattern pattern = Pattern.compile("^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$");

        Matcher matcher = pattern.matcher(correo);

        return matcher.find();
    }

    public boolean login(usuario usr){
        PreparedStatement pst = null;
        ResultSet rs = null;
        Connection con = connectDB();


        String sql = "select * from usuarios where usuario = ?";
        try{
            pst = con.prepareStatement(sql);
            pst.setString(1,usr.getUsuario());
            rs = pst.executeQuery();

            if(rs.next()){
                if(usr.getPassword().equals(rs.getString(3))){

                    String sqlUpdate = "UPDATE usuarios SET last_session = ? WHERE idUser = ?";

                    pst = con.prepareStatement(sqlUpdate);
                    pst.setString(1,usr.getLast_Session());
                    pst.setInt(2, rs.getInt(1));
                    pst.execute();

                    usr.setId(rs.getInt(1));
                    usr.setNombre(rs.getString(4));
                    usr.setIdTipo(rs.getInt(9));
                    return true;
                }
            }else{
                return false;
            }
            return false;
        } catch (SQLException e) {
            throw new RuntimeException(e);

        }
    }


}
