package org.example.sistemawisp.controller;

import javafx.animation.TranslateTransition;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.util.Duration;

import org.example.sistemawisp.model.*;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Observable;

public class HelloController {
    @FXML
    private TextField answRegister;

    @FXML
    private TextField RegisterRespuesta;

    @FXML
    private PasswordField confPswd_register;

    @FXML
    private TextField correo_register;

    @FXML
    private Button creAccButt;

    @FXML
    private Hyperlink forgotPasswd;

    @FXML
    private AnchorPane login;

    @FXML
    private Button loginBtn;

    @FXML
    private TextField nombre_register;

    @FXML
    private PasswordField pswd_login;

    @FXML
    private PasswordField pswd_register;

    @FXML
    private Button regisAccBtt;

    @FXML
    private AnchorPane registerAcc;

    @FXML
    private ComboBox<?> quesRegister;

    @FXML
    private AnchorPane slideForm;

    @FXML
    private Button tengoCuen;

    @FXML
    private TextField user_login;

    @FXML
    private TextField user_register;

    private String[] questionList = {"¿Cual es tu color favorito?","¿Cual es tu comida favorita?","¿Cuando es tu cumpleaños?","¿Cual es tu pelicula favorita?"};

    public void regLQuestionList(){
        List<String> listQ = new ArrayList<>();

        for(String data: questionList){
            listQ.add(data);
        }

        ObservableList listdata = FXCollections.observableList(listQ);
        quesRegister.setItems(listdata);

    }

    private void handle1(javafx.event.ActionEvent actionEvent) {
        tengoCuen.setVisible(true);
        creAccButt.setVisible(false);
    }

    private void handle2(javafx.event.ActionEvent actionEvent) {
        tengoCuen.setVisible(false);
        creAccButt.setVisible(true);
    }


    @FXML
    public void switchForm(ActionEvent event) {

        TranslateTransition slider = new TranslateTransition();
        if(event.getSource() == creAccButt) {
            slider.setNode(slideForm);
            slider.setToX(300);
            slider.setDuration(Duration.seconds(.5));

            slider.setOnFinished(this::handle1);
            regLQuestionList();
            slider.play();
        }else if(event.getSource() == tengoCuen) {
            slider.setNode(slideForm);
            slider.setToX(0);
            slider.setDuration(Duration.seconds(.5));


            slider.setOnFinished(this::handle2);
            slider.play();
        }
    }

    @FXML
    public void RegisAccBtt(ActionEvent actionEvent) {
        if (actionEvent.getSource() == regisAccBtt) {
            sqlUsuario modsql = new sqlUsuario();
            usuario mod = new usuario();

            String pass = new String(pswd_register.getText());
            String confPass = new String(confPswd_register.getText());

            if (user_register.getText().equals("") || nombre_register.getText().equals("") || pass.equals("") ||
                    confPass.equals("") || correo_register.getText().equals("") || quesRegister.getSelectionModel().getSelectedItem()==null ||
            answRegister.getText().equals("")) {

                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText(null);
                alert.setContentText("Debe llenar los campos vacios");
                alert.showAndWait();
            } else {
                if (pass.equals(confPass)) {
                    if (modsql.existencias(user_register.getText()) == 0) {
                        if (modsql.esEmail(correo_register.getText())) {
                            String nuevoPass = hash.sha1(pass);

                            mod.setUsuario(user_register.getText());
                            mod.setPassword(nuevoPass);
                            mod.setNombre(nombre_register.getText());
                            mod.setCorreo(correo_register.getText());
                            mod.setPregunta((String)quesRegister.getSelectionModel().getSelectedItem());
                            mod.setRespuesta(answRegister.getText());
                            mod.setIdTipo(1);


                            if (modsql.registrar(mod)) {
                                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                                alert.setTitle("EXITO");
                                alert.setHeaderText(null);
                                alert.setContentText("Registro guradado");
                                alert.showAndWait();



                                TranslateTransition slider = new TranslateTransition();
                                slider.setNode(slideForm);
                                slider.setToX(0);
                                slider.setDuration(Duration.seconds(.5));

                                slider.setOnFinished(this::handle2);
                                slider.play();

                                limpiar();
                            } else {
                                Alert alert = new Alert(Alert.AlertType.ERROR);
                                alert.setTitle("Error");
                                alert.setHeaderText(null);
                                alert.setContentText("Error al guardar");
                                alert.showAndWait();
                            }
                        } else {
                            Alert alert = new Alert(Alert.AlertType.ERROR);
                            alert.setTitle("Error");
                            alert.setHeaderText(null);
                            alert.setContentText("Formato de correo invalido");
                            alert.showAndWait();
                        }
                    } else {
                        Alert alert = new Alert(Alert.AlertType.ERROR);
                        alert.setTitle("Error");
                        alert.setHeaderText(null);
                        alert.setContentText("Usuario ya existente");
                        alert.showAndWait();
                    }

                } else {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Error");
                    alert.setHeaderText(null);
                    alert.setContentText("Las contraseñas no coinciden");
                    alert.showAndWait();
                }
            }
        }
    }

    public void limpiar(){
        user_register.setText("");
        pswd_register.setText("");
        confPswd_register.setText("");
        nombre_register.setText("");
        correo_register.setText("");
        quesRegister.getSelectionModel().clearSelection();
        answRegister.setText("");
    }

    @FXML
    public void loginBtnoo(ActionEvent actionEvent) {
        if (actionEvent.getSource() == loginBtn) {
            sqlUsuario modsql = new sqlUsuario();
            usuario mod = new usuario();

            Date date = new Date();
            DateFormat fechaHora = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

            String pass = new String(pswd_login.getText());

            if(!user_login.getText().equals("") && !pass.equals("")){
                String newPass = hash.sha1(pass);
                mod.setUsuario(user_login.getText());
                mod.setPassword(newPass);
                mod.setLast_Session(fechaHora.format(date));

                if(modsql.login(mod)){

                    Alert alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("EXITO");
                    alert.setHeaderText(null);
                    alert.setContentText("Login exitoso!");
                    alert.showAndWait();

                    try {
                        Image icon = new Image("C:\\Users\\Shivva266\\IdeaProjects\\sistemaWisp\\src\\main\\resources\\org\\example\\sistemawisp\\assets\\ico-rLogo.png");
                        Parent root = FXMLLoader.load(getClass().getResource("/org/example/sistemawisp/mainIco-r.fxml"));
                        Stage stage = new Stage();
                        stage.getIcons().add(icon);
                        Scene scene = new Scene(root);

                        stage.setScene(scene);
                        stage.show();

                        loginBtn.getScene().getWindow().hide();

                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }

                }else{
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Error");
                    alert.setHeaderText(null);
                    alert.setContentText("Error al login");
                }

            }else{
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText(null);
                alert.setContentText("Debe llenar los campos vacios");
            }



        }
    }
}




