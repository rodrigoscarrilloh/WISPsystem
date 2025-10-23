package org.example.sistemawisp.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

import javafx.scene.input.MouseEvent;
import org.example.sistemawisp.model.clientes;
import org.example.sistemawisp.model.db2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import static org.example.sistemawisp.model.db2.connectDB2;

public class controllerAddClient {

    @FXML
    private Button addClientButton;

    @FXML
    private TextField addressClient;

    @FXML
    private TextField antennaClient;

    @FXML
    private Button cleanClientButton;

    @FXML
    private TextField emailClient;

    @FXML
    private TextField ipClient;

    @FXML
    private TextField lastNameM;

    @FXML
    private TextField lastNameP;

    @FXML
    private TextField macClient;

    @FXML
    private TextField nameClient;

    @FXML
    private TextField packetClient;

    @FXML
    private TextField passClient;

    @FXML
    private DatePicker payClient;

    @FXML
    private TextField phoneClient;

    @FXML
    private TextField routerClient;

    PreparedStatement pst = null;
    ResultSet rs = null;
    Connection con = null;
    clientes Clientes = null;
    String query = null;


    @FXML
    private void clean() {
        nameClient.setText("");
        lastNameP.setText("");
        lastNameM.setText("");
        addressClient.setText("");
        phoneClient.setText("");
        emailClient.setText("");
        payClient.setValue(null);
        packetClient.setText("");
        antennaClient.setText("");
        routerClient.setText("");
        ipClient.setText("");
        macClient.setText("");
        passClient.setText("");
    }

    @FXML
    private void save(MouseEvent event) {
        con = db2.connectDB2();
        String name = nameClient.getText();
        String address = addressClient.getText();
        String antenna = antennaClient.getText();
        String email = emailClient.getText();
        String ip = ipClient.getText();
        String lastNameMa = lastNameM.getText();
        String mac = macClient.getText();
        String packet = packetClient.getText();
        String pass = passClient.getText();
        String phone = phoneClient.getText();
        String router = routerClient.getText();
        String lastNamePa = lastNameP.getText();
        String pago = String.valueOf(payClient.getValue());

        if(name.isEmpty()||address.isEmpty()||lastNamePa.isEmpty()||pago.isEmpty()||lastNameMa.isEmpty()||packet.isEmpty()||phone.isEmpty()){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setHeaderText(null);
            alert.setContentText("Rellena los campos obligatorios");
            alert.showAndWait();
        }else{
            getQuery();
            insert();
            clean();
        }


    }

    private void getQuery() {

        query = "INSERT INTO `usuario`(`nombre`, `apellidoP`, `apellidoM`, `direccion`, `telefono`, `email`, `pago`, `paquete`, `modeloAntena`, `router`, `ip`, `mac`, `contrasena`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";

    }

    private void insert() {
        try {
            pst = con.prepareStatement(query);
            pst.setString(1, nameClient.getText());
            pst.setString(2, lastNameP.getText());
            pst.setString(3, lastNameM.getText());
            pst.setString(4, addressClient.getText());
            pst.setString(5, phoneClient.getText());
            pst.setString(6, emailClient.getText());
            pst.setString(7, String.valueOf(payClient.getValue()));
            pst.setString(8, packetClient.getText());
            pst.setString(9, antennaClient.getText());
            pst.setString(10, routerClient.getText());
            pst.setString(11, ipClient.getText());
            pst.setString(12, macClient.getText());
            pst.setString(13, passClient.getText());
            pst.execute();

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setHeaderText(null);
            alert.setContentText("Registro agregado");
            alert.showAndWait();


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @FXML
    void cleanButton(MouseEvent event) {
        clean();
    }

}
