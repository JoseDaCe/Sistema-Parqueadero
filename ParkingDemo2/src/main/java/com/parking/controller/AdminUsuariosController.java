
package com.parking.controller;

import com.parking.data.Session;
import com.parking.model.Rol;
import com.parking.model.Usuario;
import com.parking.service.UsuarioService;
import com.parking.util.PasswordUtil;
import java.util.Optional;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;



public class AdminUsuariosController {
    
@FXML private TextField txtUsuario;
@FXML private PasswordField txtPassword;
@FXML private ComboBox<Rol> cmbRol;
@FXML private Label lblMensaje;
@FXML private Button btnCrear;
@FXML private Button btnCancelar;

@FXML private TableView<Usuario> tablaUsuarios;
@FXML private TableColumn<Usuario, Integer> colId;
@FXML private TableColumn<Usuario, String> colUsername;
@FXML private TableColumn<Usuario, Rol> colRol;
@FXML private TableColumn<Usuario, Void> colAccion;

private UsuarioService usuarioService = new UsuarioService();
private ObservableList<Usuario> lista = FXCollections.observableArrayList();
private Usuario usuarioEnEdicion = null;

@FXML
public void initialize(){
    
    if (Session.getUsuarioActual().getRol() != Rol.ADMIN) {
        lblMensaje.setText("Acceso denegado");
        return;
    }
    
    cmbRol.getItems().addAll(Rol.ADMIN, Rol.OPERADOR);
    
    colId.setCellValueFactory(new PropertyValueFactory<>("id"));
    colUsername.setCellValueFactory(new PropertyValueFactory<>("username"));
    colRol.setCellValueFactory(new PropertyValueFactory<>("rol"));
    
    tablaUsuarios.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
    
    colId.setMinWidth(120);
    colUsername.setMinWidth(120);
    colRol.setMinWidth(120);
    colAccion.setMinWidth(120);
    
    agregarBotonesAccion();
    cargarUsuarios();
    
} 
    
    
    @FXML
    private void crearUsuario(){
        
        String user = txtUsuario.getText() != null ? txtUsuario.getText().trim(): "";
        String pass = txtPassword.getText() != null ? txtPassword.getText().trim(): "";
        Rol rol = cmbRol.getValue();
        
        
        if (user.isEmpty() || pass.isEmpty() || rol == null) {
            mostrarError("Complete los campos");
            return;
        }
        
        
        if (usuarioEnEdicion != null) {
            
            usuarioEnEdicion.setUsername(user);
            //usuarioEnEdicion.setPassword(pass);
            usuarioEnEdicion.getRol();
            
            
            
            if (pass != null && !pass.trim().isEmpty()) {
                
                usuarioEnEdicion.setPassword(PasswordUtil.hash(pass));
            }
            
            usuarioService.actualizarUsuario(usuarioEnEdicion);
            
            mostrarExito("Usuario actualizado");
            limpiar();
            cargarUsuarios();
            cancelarEdicion();
            
        }else{
        Usuario u = new Usuario();
        u.setUsername(user);
        u.setPassword(PasswordUtil.hash(pass) );
        u.setRol(rol);
        
        boolean creado = usuarioService.crear(u);
        
        if (creado) {
            mostrarExito("Usuario creado correctamente");
            limpiar();
            cargarUsuarios();
        }else{
            mostrarError("No se pudo crear el usuario");
        }
       }
        
    }
    
    public void cargarUsuarios(){
        lista.setAll(usuarioService.listar());
        tablaUsuarios.setItems(lista);
    }
    
    private void limpiar(){
        txtUsuario.clear();
        txtPassword.clear();
        cmbRol.setValue(null);
        txtUsuario.requestFocus();
        
        usuarioEnEdicion = null;

        btnCrear.setText("Crear");
        btnCrear.setStyle("-fx-background-color: #006B72; -fx-text-fill: white;");
        
    }
    
    
    private void mostrarExito(String mensaje){
        lblMensaje.setStyle("-fx-text-fill: green;");
        lblMensaje.setText(mensaje);
    }
    
    private void  mostrarError(String mensaje){
        lblMensaje.setStyle("-fx-text-fill: red;");
        lblMensaje.setText(mensaje);
    }
    
    private void agregarBotonesAccion(){
        colAccion.setCellFactory(param -> new TableCell<Usuario, Void>() {
            private final Button btnEditar = new Button("Editar");
            private final Button btnEliminar = new Button("Eliminar");
            private final HBox container = new HBox(10, btnEditar, btnEliminar);
            
            {
                btnEditar.getStyleClass().add("btn-orange");
                btnEliminar.getStyleClass().add("btn-danger");
                
                btnEditar.setOnAction(e -> {
                    Usuario usuario = getTableView().getItems().get(getIndex());
                    editarUsuario(usuario);
                     
                });
                
                btnEliminar.setOnAction(e ->{
                    Usuario usuario = getTableView().getItems().get(getIndex());
                    eliminarUsuario(usuario);
                });
                
                container.setAlignment(Pos.CENTER);
            
            }
            @Override
            protected void updateItem(Void item, boolean empty){
                
                super.updateItem(item, empty);
                setGraphic(empty ? null : container);
                
            } 
        });
    }
    
    public void eliminarUsuario(Usuario u){
        if (u.getId() == Session.getUsuarioActual().getId()) {
            mostrarError("No puedes eliminar tu propio usuario");
            
            return;
        }
        
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmar Eliminacion");
        alert.setHeaderText(null);
        alert.setContentText("Desea eliminar el usuario: " + u.getUsername() + "?" );
        
        Optional<ButtonType> result = alert.showAndWait();
        
        if (result.isPresent() && result.get() == ButtonType.OK) {
            usuarioService.eliminarUsuario(u.getId());
            cargarUsuarios();
            mostrarExito("Usuario eliminado correctamente");
        }
        
    }
    
    public void editarUsuario(Usuario u){
        usuarioEnEdicion = u;
        
        txtUsuario.setText(u.getUsername());
        txtPassword.setText(u.getPassword());
        cmbRol.setValue(u.getRol());
        
        btnCrear.setText("Actualizar");
        
        //btnCrear.setStyle("-fx-background-color: #fb8500; -fx-text-fill:white;");
        btnCrear.getStyleClass().add("btnorange");
        btnCancelar.setVisible(true);
        btnCancelar.setManaged(true);
       
    }
    
    @FXML
    private void cancelarEdicion(){
        limpiar();
        btnCancelar.setVisible(false);
        btnCancelar.setManaged(false);
    }

}

