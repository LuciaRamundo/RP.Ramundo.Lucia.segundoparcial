package models;

import exceptions.NombreInvalidoException;
import java.time.LocalDate;



public class Ecologico extends Producto {
    private String etiquetaEcologica;

    public Ecologico(String nombre, String concentracion, LocalDate vencimiento, String etiquetaEcologica) throws NombreInvalidoException {
        super(nombre, concentracion, vencimiento);
        this.etiquetaEcologica = etiquetaEcologica;
    }

    public String getEtiquetaEcologica() { 
        return etiquetaEcologica; 
        
    }
    
    public void setEtiquetaEcologica(String etiquetaEcologica) { 
        this.etiquetaEcologica = etiquetaEcologica; 
    }

    @Override 
    public String getTipo() { 
        return "Ecológico"; 
    }
    
    @Override 
    public String getDatoExtra() { 
        return "Etiqueta: " + etiquetaEcologica; 
    }
    
    
}

