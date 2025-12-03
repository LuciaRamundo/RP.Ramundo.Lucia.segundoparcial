package controllers;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import models.Producto;
import utils.LimpiezaService;

public class FormularioProximosVencerController implements Initializable {

    @FXML 
    private ListView<Producto> listViewProximos;
    
    @FXML 
    private Button btnExportar;

    private LimpiezaService service;

    public void setService(LimpiezaService s) {
        this.service = s;
        refrescarLista();
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
    }

    private void refrescarLista() {
        if (service == null) return;
        listViewProximos.getItems().setAll(service.getProximosAVencer());
    }

    @FXML private void exportar() {
        try {
            service.exportarProximosAVencer();
            new Alert(Alert.AlertType.INFORMATION, "Archivo proximos_vencer.json guardado").show();
        } catch (IOException ex) {
            new Alert(Alert.AlertType.ERROR, "Error al guardar: " + ex.getMessage()).show();
        }
        
    }
}
