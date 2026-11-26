package Modelo;

import java.util.ArrayList;

public class Paciente {
    private int dni;
    private String Nombre;
    private int prioridad;

    public Paciente(String Nombre, int prioridad) {
        this.Nombre = Nombre;
        this.prioridad = prioridad;
    }
    
    public String TipoPrioridad() {
        switch (prioridad) {
            case 1:
                return "Emergencia";
            case 2:
                return "Urgencia";
            case 3:
                return "Moderado";
            case 4:
                return "Leve";
            default:
                return "Desconocido";
        }
    }
    
    public int getPrioridad() {
        return prioridad;
    }
    
    public void setPrioridad(int prioridad) {
        this.prioridad = prioridad;
    }
    
    public int getDni() {
        return dni;
    }

    public void setDni(int dni) {
        this.dni = dni;
    }
    
    
    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }
    
    @Override
    public String toString() {
        return Nombre+","+prioridad;
    }
}
