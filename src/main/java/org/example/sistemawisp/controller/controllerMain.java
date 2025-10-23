package org.example.sistemawisp.controller;


import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Callback;
import javafx.geometry.Insets;
import org.example.sistemawisp.model.clientes;
import org.example.sistemawisp.model.clientesU;
import org.example.sistemawisp.model.db2;


import java.awt.*;
import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Optional;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;

import static org.example.sistemawisp.model.database.connectDB;
import static org.example.sistemawisp.model.db2.connectDB2;

public class controllerMain implements Initializable {

        @FXML
        private TableColumn<clientes, String> addressClient;

        @FXML
        private TableColumn<clientes, String> idClient;

        @FXML
        private TableColumn<clientes, String> nameClient;

        @FXML
        private Button newClientButton;

        @FXML
        private TextField busquedaClientes;

        @FXML
        private TableColumn<clientes, String> packetClient;

        @FXML
        private TableColumn<clientes, String> payClient;

        @FXML
        private TableColumn<clientes, String> phoneClient;

        @FXML
        private Button printListButton;

        @FXML
        private TableView<clientes> tableClients;

        @FXML
        private Button updateListButton;

        @FXML
        private TableColumn<clientes, String> editCliente;

        PreparedStatement pst = null;
        ResultSet rs = null;
        Connection con = connectDB2();
        clientes Clientes = null;
        clientesU ClientesU = null;
        String query = null;

        ObservableList<clientes> clientesList = FXCollections.observableArrayList();

        @Override
        public void initialize(URL url, ResourceBundle rb) {
            loadDate();
            refresh();

            //filtrar informacion
            FilteredList<clientes> datosFiltrados = new FilteredList<>(clientesList, b -> true);

            busquedaClientes.textProperty().addListener((observable, oldValue, newValue) -> {
                datosFiltrados.setPredicate(cliente -> {
                    // Caso: campo de búsqueda vacío
                    if (newValue == null || newValue.isEmpty()) return true;

                    String search = newValue.toLowerCase();

                    // 1. Búsqueda en campos String (nombre, dirección, teléfono)
                    boolean coincideNombre = cliente.getNombre() != null &&
                            cliente.getNombre().toLowerCase().contains(search);

                    boolean coincideDireccion = cliente.getDireccion() != null &&
                            cliente.getDireccion().toLowerCase().contains(search);

                    boolean coincideTelefono = cliente.getTelefono() != null &&
                            cliente.getTelefono().toLowerCase().contains(search);

                    // 2. Búsqueda en campo numérico (paquete)
                    String paqueteStr = String.valueOf(cliente.getPaquete());
                    boolean coincidePaquete = paqueteStr.contains(search);

                    // 3. Búsqueda en fecha (java.sql.Date)
                    boolean coincideFecha = false;
                    if (cliente.getPago() != null) {
                        // Usar el formato ISO estándar yyyy-MM-dd (que coincide con java.sql.Date)
                        String fechaStr = cliente.getPago().toString(); // Formato: "yyyy-MM-dd"
                        coincideFecha = fechaStr.contains(search);
                    }

                    // Combinar todas las condiciones
                    return coincideNombre || coincideDireccion || coincideTelefono || coincidePaquete || coincideFecha;
                });
            });

            SortedList<clientes> sortedData = new SortedList<>(datosFiltrados);
            sortedData.comparatorProperty().bind(tableClients.comparatorProperty());
            tableClients.setItems(sortedData);
        }

        private void loadDate() {

            con = db2.connectDB2();

            idClient.setCellValueFactory(new PropertyValueFactory<>("id"));
            nameClient.setCellValueFactory(new PropertyValueFactory<>("nombre"));
            addressClient.setCellValueFactory(new PropertyValueFactory<>("direccion"));
            phoneClient.setCellValueFactory(new PropertyValueFactory<>("telefono"));
            packetClient.setCellValueFactory(new PropertyValueFactory<>("paquete"));
            payClient.setCellValueFactory(new PropertyValueFactory<>("pago"));

            Callback<TableColumn<clientes, String>, TableCell<clientes, String>> cellFactory = (TableColumn<clientes, String> param) -> {
                final TableCell<clientes, String> cell = new TableCell<clientes, String>() {
                    @Override
                    public void updateItem(String item, boolean empty) {
                        super.updateItem(item, empty);
                        if (empty) {
                            setGraphic(null);
                            setText(null);
                        } else {
                            Image iconDelete = new Image("C:\\Users\\Shivva266\\IdeaProjects\\sistemaWisp\\src\\main\\resources\\org\\example\\sistemawisp\\assets\\delete.png");
                            ImageView iv = new ImageView(iconDelete);

                            Image iconModifier = new Image("C:\\Users\\Shivva266\\IdeaProjects\\sistemaWisp\\src\\main\\resources\\org\\example\\sistemawisp\\assets\\trash.png");
                            ImageView i = new ImageView(iconModifier);

                            iv.setOnMouseClicked((MouseEvent event) -> {
                                Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                                alert.setTitle("Confirmacion");
                                alert.setHeaderText(null);
                                alert.setContentText("¿Estas seguro de eliminar este usuario?");
                                Optional<ButtonType> result = alert.showAndWait();
                                if(result.get()==ButtonType.OK){
                                    try {
                                        Clientes = tableClients.getSelectionModel().getSelectedItem();
                                        query = "DELETE FROM `usuario` WHERE id_usuario=?";
                                        Connection con = connectDB2();
                                        pst = con.prepareStatement(query);
                                        pst.setInt(1,Clientes.getId());
                                        pst.executeUpdate();
                                        refresh();

                                    } catch (SQLException ex) {
                                        Logger.getLogger(controllerMain.class.getName()).log(Level.SEVERE, null, ex);
                                    }

                                }

                            refresh();

                            });

                            i.setOnMouseClicked((MouseEvent event) -> {
                               Clientes = tableClients.getSelectionModel().getSelectedItem();

                                try {
                                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/sistemawisp/modifierClient.fxml"));
                                    Parent root = loader.load();
                                    controllerModifier modifierController = loader.getController();

                                    String query = "SELECT * FROM usuario WHERE id_usuario = ?";
                                    Connection con = connectDB2();
                                    PreparedStatement pst = con.prepareStatement(query);
                                    pst.setInt(1, Clientes.getId());
                                    ResultSet rs = pst.executeQuery();

                                    if (rs.next()) {
                                        // Pasar los datos directamente al controlador
                                        modifierController.setTextField(
                                                rs.getInt("id_usuario"),
                                                rs.getString("nombre"),
                                                rs.getString("direccion"),
                                                rs.getString("modeloAntena"),
                                                rs.getString("email"),
                                                rs.getString("ip"),
                                                rs.getString("apellidoM"),
                                                rs.getString("apellidoP"),
                                                rs.getString("mac"),
                                                rs.getInt("paquete"),
                                                rs.getString("telefono"),
                                                rs.getString("router"),
                                                rs.getDate("pago").toLocalDate()
                                        );

                                        // Mostrar la ventana
                                        Stage stage = new Stage();
                                        stage.setScene(new Scene(root));
                                        stage.initStyle(StageStyle.UTILITY);
                                        stage.show();
                                    } else {
                                        throw new SQLException("Cliente no encontrado en la base de datos");
                                    }


                                } catch (IOException ex) {
                                    Logger.getLogger(controllerMain.class.getName()).log(Level.SEVERE, null, ex);
                                } catch (SQLException e) {
                                    throw new RuntimeException(e);
                                }

                            });

                            HBox managebtn = new HBox(i, iv);
                            managebtn.setStyle("-fx-alignment:center");
                            HBox.setMargin(iv, new Insets(2, 2, 0, 3));
                            HBox.setMargin(i, new Insets(2, 3, 0, 2));

                            setGraphic(managebtn);

                            setText(null);

                        }
                    }
                };
                return cell;
            };
            editCliente.setCellFactory(cellFactory);
            tableClients.setItems(clientesList);
        }

        @FXML
        public void refresh() {
            clientesList.clear();
            try{
                query = "SELECT * FROM `usuario`";
                pst = con.prepareStatement(query);
                rs = pst.executeQuery();
                while(rs.next()){
                    clientesList.add(new clientes(rs.getInt("id_usuario"),
                            rs.getString("nombre"),
                            rs.getString("direccion"),
                            rs.getString("telefono"),
                            rs.getInt("paquete"),
                            rs.getDate("pago")));
                    tableClients.setItems(clientesList);
                }
            } catch (SQLException e){
                Logger.getLogger(controllerMain.class.getName()).log(Level.SEVERE, null, e);
            }
        }

        @FXML
        public void addClient(MouseEvent event) {
            try {
                Parent parent = FXMLLoader.load(getClass().getResource("/org/example/sistemawisp/addClient.fxml"));
                Scene scene = new Scene(parent);
                Stage stage = new Stage();
                stage.setScene(scene);
                stage.initStyle(StageStyle.UTILITY);
                stage.show();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        @FXML
        public void actualizarLista(MouseEvent event) {
            refresh();
        }

}


