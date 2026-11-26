/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author Angel
 */
public class Pila {
    private Paciente[] pila;
    private int tope;

    // Constructor
    public Pila(int capacidad) {
        pila = new Paciente[capacidad];
        tope = -1; // Indica que la pila está vacía
    }

    // Método para apilar un paciente
    public void apilar(Paciente paciente) {
        if (tope < pila.length - 1) {
            pila[++tope] = paciente;  // Incrementa el tope y agrega el paciente
        } else {
            System.out.println("Pila llena. No se puede apilar más pacientes.");
        }
    }

    // Método para desapilar un paciente
    public Paciente desapilar() {
        if (tope >= 0) {
            Paciente paciente = pila[tope];
            pila[tope--] = null;  // Desapila el paciente y decrementa el tope
            return paciente;
        }
        return null;  // Si la pila está vacía, no hay pacientes para desapilar
    }

    // Método para ver el paciente en la cima de la pila
    public Paciente verUltimo() {
        if (tope >= 0) {
            return pila[tope];
        }
        return null;  // Si la pila está vacía
    }

    // Método para verificar si la pila está vacía
    public boolean estaVacia() {
        return tope == -1;  // La pila está vacía si el tope es -1
    }

    // Método para obtener el tamaño de la pila
    public int tamaño() {
        return tope + 1;
    }

    public Paciente[] getPila() {
        return pila;
    }

    public void setPila(Paciente[] pila) {
        this.pila = pila;
    }

    public int getTope() {
        return tope;
    }

    public void setTope(int tope) {
        this.tope = tope;
    }
    
}

