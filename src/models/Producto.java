package models;

import exceptions.NombreInvalidoException;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;
import java.time.format.DateTimeFormatter;


public abstract class Producto implements Serializable {
    
    private String nombre;
    private String concentracion;
    private LocalDate vencimiento;

    public Producto(String nombre, String concentracion, LocalDate vencimiento) throws NombreInvalidoException {
        setNombre(nombre);
        this.concentracion = concentracion;
        setVencimiento(vencimiento);
    }

    public String getNombre() { 
        return nombre; 
    }
    
    public void setNombre(String nombre) throws NombreInvalidoException {
        if (nombre == null) throw new NombreInvalidoException("El nombre no puede ser vacío");
        String t = nombre.trim();
        if (t.isEmpty()) throw new NombreInvalidoException("El nombre no puede ser vacío");
        if (t.matches(".*\\d.*")) throw new NombreInvalidoException("El nombre no puede contener números");
        this.nombre = t;
    }

    public String getConcentracion() { 
        return concentracion; 
    }
    
    
    public void setConcentracion(String concentracion) { 
        this.concentracion = concentracion; 
    }

    public LocalDate getVencimiento() { 
        return vencimiento; 
    }
    
    public void setVencimiento(LocalDate vencimiento) {
        if (vencimiento == null) throw new IllegalArgumentException("Fecha inválida");
        if (!vencimiento.isAfter(LocalDate.now()))
            throw new IllegalArgumentException("No se puede cargar un producto ya vencido");
        this.vencimiento = vencimiento;
    }

    public boolean estaProximoAVencer() {
        LocalDate limite = LocalDate.now().plusDays(60);
        return !vencimiento.isAfter(limite) && vencimiento.isAfter(LocalDate.now());
    }

    public abstract String getTipo();
    public abstract String getDatoExtra();

    @Override
    public String toString() {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return String.format("%s | %s | %s | Vence: %s | %s",
            getTipo(), nombre, concentracion, vencimiento.format(f), getDatoExtra());
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Producto p)) return false;
        return nombre.equalsIgnoreCase(p.nombre) &&
               concentracion.equalsIgnoreCase(p.concentracion) &&
               vencimiento.equals(p.vencimiento);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre.toLowerCase(), concentracion.toLowerCase(), vencimiento);
    }
}
