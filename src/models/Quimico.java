package models;

import exceptions.NombreInvalidoException;
import java.time.LocalDate;

public class Quimico extends Producto {
    private String advertencia;

    public Quimico(String nombre, String concentracion, LocalDate vencimiento, String advertencia) throws NombreInvalidoException {
        super(nombre, concentracion, vencimiento);
        this.advertencia = advertencia;
    }

    
    public String getAdvertencia() { 
        return advertencia; 
    }
    
    public void setAdvertencia(String advertencia) { 
        this.advertencia = advertencia; 
    }

    @Override public String getTipo() { 
        return "Químico"; 
    }
    
    @Override public String getDatoExtra() { 
        return "Advertencia: " + advertencia; 
    }
    
    
    
}
