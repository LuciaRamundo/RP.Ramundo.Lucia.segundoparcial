package controllers;

import exceptions.NombreInvalidoException;
import exceptions.ProductoDuplicadoException;
import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.stage.Stage;
import models.*;
import utils.LimpiezaService;


public class FormularioProductoController implements Initializable {

    @FXML 
    private TextField txtNombre;
    
    @FXML 
    private TextField txtConcentracion;
    
    @FXML 
    private DatePicker dateVencimiento;
    
    @FXML 
    private ChoiceBox<String> cbTipo;
    
    @FXML 
    private Label lblDatoExtra;
   
    @FXML 
    private TextField txtDatoExtra;
    
    @FXML 
    private Button btnConfirmar;
    
    @FXML 
    private Button btnCancelar;

    private LimpiezaService service;
    private Producto productoOriginal;

    public void setService(LimpiezaService s) { 
        this.service = s; 
    }
    
    
    public void setProductoOriginal(Producto p) {
        this.productoOriginal = p;
        
        if (p != null) {
            
            txtNombre.setText(p.getNombre());
            txtConcentracion.setText(p.getConcentracion());
            dateVencimiento.setValue(p.getVencimiento());
            cbTipo.setValue(p.getTipo());
            
            if (p instanceof Quimico q) txtDatoExtra.setText(q.getAdvertencia());
            if (p instanceof Ecologico e) txtDatoExtra.setText(e.getEtiquetaEcologica());
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        cbTipo.setItems(FXCollections.observableArrayList("Químico", "Ecológico"));
        cbTipo.setValue("Químico");
        cbTipo.valueProperty().addListener((obs, old, nuevo) -> {
            lblDatoExtra.setText(nuevo.equals("Químico") ? "Advertencia:" : "Etiqueta ecológica:");
        });
    }

    @FXML 
    private void confirmar() {
        try {
            String nombre = txtNombre.getText();
            String concentracion = txtConcentracion.getText();
            LocalDate venc = dateVencimiento.getValue();
            String datoExtra = txtDatoExtra.getText();

            if (nombre == null || nombre.trim().isEmpty()
                    || concentracion == null || concentracion.trim().isEmpty()
                    || venc == null || datoExtra == null || datoExtra.trim().isEmpty()) {
                mostrarError("Completa todos los campos");
                return;
            }

            Producto nuevo;
            if (cbTipo.getValue().equals("Químico")) {
                nuevo = new Quimico(nombre, concentracion, venc, datoExtra);
            } else {
                nuevo = new Ecologico(nombre, concentracion, venc, datoExtra);
            }

            if (productoOriginal == null) {
                service.agregar(nuevo);
                new Alert(Alert.AlertType.INFORMATION, "Producto agregado").show();
            } else {
                service.modificar(productoOriginal, nuevo);
                new Alert(Alert.AlertType.INFORMATION, "Producto modificado").show();
            }
            
            cerrar();
        } catch (NombreInvalidoException ex) {
            mostrarError(ex.getMessage());
        } catch (ProductoDuplicadoException ex) {
            mostrarError(ex.getMessage());
        } catch (IllegalArgumentException ex) {
            mostrarError(ex.getMessage());
        } catch (Exception ex) {
            mostrarError("Error inesperado: " + ex.getMessage());
        }
    }

    @FXML 
    private void cancelar() { 
        cerrar(); 
    }

    private void cerrar() {
        Stage stage = (Stage) btnCancelar.getScene().getWindow();
        stage.close();
    }

    private void mostrarError(String msg) {
        new Alert(Alert.AlertType.ERROR, msg).show();
    }
    
    
}
