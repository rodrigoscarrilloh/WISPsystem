package org.example.sistemawisp.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import org.example.sistemawisp.model.clientes;
import org.example.sistemawisp.model.clientesU;
import org.example.sistemawisp.model.db2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class controllerModifier {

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
    clientesU ClientesU = null;
    String query = null;
    boolean update ;
    int clientID = 0;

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
            query = "UPDATE `usuario` SET `nombre`=?, `apellidoP`=?, `apellidoM`=?, " +
                    "`direccion`=?, `telefono`=?, `email`=?, `pago`=?, `paquete`=?, " +
                    "`modeloAntena`=?, `router`=?, `ip`=?, `mac`=?, `contrasena`=? WHERE id_usuario = '"+clientID+"'";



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


    void setTextField(int id, String name, String address, String antenna, String email, String ip, String lastNameMa, String lastNamePa, String mac,
                      int pack, String phone, String router, LocalDate pago) {
        clientID = id;
        nameClient.setText(name);
        addressClient.setText(address);
        antennaClient.setText(antenna);
        emailClient.setText(email);
        ipClient.setText(ip);
        lastNameM.setText(lastNameMa);
        lastNameP.setText(lastNamePa);
        macClient.setText(mac);
        packetClient.setText(String.valueOf(pack));
        //passClient.setText(pass);
        phoneClient.setText(phone);
        routerClient.setText(router);
        payClient.setValue(pago);


    }

    void update(boolean b){
        this.update=b;
    }




}


/*
* Clientes = tableClients.getSelectionModel().getSelectedItem();
                                FXMLLoader loader = new FXMLLoader ();
                                loader.setLocation(getClass().getResource("/tableView/modifierClient.fxml"));
                                try {
                                    loader.load();
                                } catch (IOException ex) {
                                    Logger.getLogger(controllerMain.class.getName()).log(Level.SEVERE, null, ex);
                                }

                                controllerModifier Controllermodifier = loader.getController();
                                Controllermodifier.update(true);
                                Controllermodifier.setTextField(Clientes.getId(), Clientes.getNombre(),
                                        student.getBirth().toLocalDate(),student.getAdress(), student.getEmail());
                                Parent parent = loader.getRoot();
                                Stage stage = new Stage();
                                stage.setScene(new Scene(parent));
                                stage.initStyle(StageStyle.UTILITY);
                                stage.show();
*
*
*
*
*
*
*
* */


