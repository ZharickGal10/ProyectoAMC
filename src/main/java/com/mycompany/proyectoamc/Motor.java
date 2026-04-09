package com.mycompany.proyectoamc;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Usuario
 */
public class Motor {

    // Atributos
    private String tipo;
    private int potencia;
    private double voltaje;
    private boolean encendido;
    private String marca;

    // Constructor
    public Motor(String tipo, int potencia, double voltaje, boolean encendido, String marca) {
        this.tipo = tipo;
        this.potencia = potencia;
        this.voltaje = voltaje;
        this.encendido = encendido;
        this.marca = marca;
    }

    // Getters y Setters
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public int getPotencia() { return potencia; }
    public void setPotencia(int potencia) { this.potencia = potencia; }

    public double getVoltaje() { return voltaje; }
    public void setVoltaje(double voltaje) { this.voltaje = voltaje; }

    public boolean isEncendido() { return encendido; }
    public void setEncendido(boolean encendido) { this.encendido = encendido; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    // Métodos (NO getters/setters)
    public void encender() {
        encendido = true;
        System.out.println("Motor encendido");
    }

    public void apagar() {
        encendido = false;
        System.out.println("Motor apagado");
    }

    public void aumentarPotencia(int incremento) {
        potencia += incremento;
    }

    public void mostrarInfo() {
        System.out.println("Motor: " + marca + " - " + tipo);
    }

    public void verificarEstado() {
        System.out.println(encendido ? "Activo" : "Inactivo");
    }
}

