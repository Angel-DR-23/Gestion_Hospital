package Modelo;

import java.util.Arrays;

public class Emergencia {
    private Paciente cola[];
    private int first,last;
    public Emergencia(int n){
        cola =new Paciente [n];
        colavacia();
    }
    public void colavacia(){
        first=last=-1;
    }
    public void insertaElemento(Paciente nuevo){
        int indMax=cola.length;
        if (last<indMax) {
            last++;
            cola[last]= nuevo;
            if (first==-1)
                first++;
        }
    }
    public Paciente eliminaElemento(){
        Paciente nuevo=null;
        if (first>=0){
            nuevo=cola[first];
            first++;
        if (first>last)
            colavacia();   
        }
        return nuevo;
    }
    public String muestraArreglo() {
        String cadena = "[";
        if (first >= 0) {
            for (int i = first; i <= last; i++) {
                cadena += cola[i].toString() + ",";
            }
        }
        cadena += "]";
        return cadena;
    }

    public int getFirst() {
        return first;
    }

    public void setFirst(int first) {
        this.first = first;
    }

    public int getLast() {
        return last;
    }

    public void setLast(int last) {
        this.last = last;
    }

    public Paciente[] getCola() {
        return cola;
    }

    public void setCola(Paciente[] cola) {
        this.cola = cola;
    }
    
}
