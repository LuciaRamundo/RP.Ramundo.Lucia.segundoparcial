package controllers;

import java.io.IOException;
import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;
import models.Producto;
import utils.LimpiezaService;

public class FormularioPrincipalController implements Initializable {

    @FXML 
    private ListView<Producto> listViewProductos;
    
    @FXML 
    private Button btnAgregar;
    
    @FXML 
    private Button btnModificar;
    
    @FXML 
    private Button btnEliminar;
    
    @FXML 
    private Button btnProximosVencer;

    private LimpiezaService service;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        service = new LimpiezaService();
        refrescarLista();
    }

    
    @FXML 
    private void agregar(ActionEvent e) { 
        abrirFormulario(null); 
    }

    @FXML 
    private void modificar(ActionEvent e) {
        Producto p = listViewProductos.getSelectionModel().getSelectedItem();
        
        if (p == null) {
            new Alert(Alert.AlertType.WARNING, "Selecciona un producto para modificar").show();
            return;
        }
        
        abrirFormulario(p);
    }

    @FXML 
    private void eliminar(ActionEvent e) {
        
        Producto p = listViewProductos.getSelectionModel().getSelectedItem();
        
        if (p == null) {
            new Alert(Alert.AlertType.WARNING, "Selecciona un producto para eliminar").show();
            return;
        }
        
        Alert a = new Alert(Alert.AlertType.CONFIRMATION);
        a.setTitle("Eliminar producto");
        a.setHeaderText("¿Esta seguro que desea eliminar este producto?");
        a.setContentText(p.toString());
        Optional<ButtonType> res = a.showAndWait();
        if (res.isPresent() && res.get() == ButtonType.OK) {
            service.eliminar(p);
            refrescarLista();
            new Alert(Alert.AlertType.INFORMATION, "Producto eliminado").show();
        }
    }

    @FXML 
    private void verProximosVencer(ActionEvent e) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/formularioProximosVencer.fxml"));
            Parent root = loader.load();
            FormularioProximosVencerController c = loader.getController();
            c.setService(service);
            Stage s = new Stage();
            s.initModality(Modality.APPLICATION_MODAL);
            s.setTitle("Próximos a Vencer");
            s.setScene(new Scene(root));
            s.showAndWait();
            refrescarLista();
        } catch (IOException ex) {
            new Alert(Alert.AlertType.ERROR, "Error al abrir ventana: " + ex.getMessage()).show();
        }
    }

    private void abrirFormulario(Producto p) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/formularioProducto.fxml"));
            Parent root = loader.load();
            FormularioProductoController c = loader.getController();
            c.setService(service);
            c.setProductoOriginal(p);
            Stage s = new Stage();
            s.initModality(Modality.APPLICATION_MODAL);
            s.setTitle(p == null ? "Nuevo Producto" : "Modificar Producto");
            s.setScene(new Scene(root));
            s.showAndWait();
            refrescarLista();
        } catch (IOException ex) {
            new Alert(Alert.AlertType.ERROR, "Error al abrir formulario: " + ex.getMessage()).show();
        }
    }

    private void refrescarLista() {
        listViewProductos.getItems().setAll(service.getTodos());
    }
    
    
    
    
}
