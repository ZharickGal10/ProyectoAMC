package com.mycompany.proyectoamc;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Usuario
 */
public class Sensor {

    private String tipo;
    private double valor;
    private String unidad;
    private boolean activo;
    private String ubicacion;

    public Sensor(String tipo, double valor, String unidad, boolean activo, String ubicacion) {
        this.tipo = tipo;
        this.valor = valor;
        this.unidad = unidad;
        this.activo = activo;
        this.ubicacion = ubicacion;
    }

    // Getters y Setters
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }

    public String getUnidad() { return unidad; }
    public void setUnidad(String unidad) { this.unidad = unidad; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }

    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }

    // Métodos
    public void activar() { activo = true; }
    public void desactivar() { activo = false; }
    public void leerValor() {
        System.out.println("Valor: " + valor + " " + unidad);
    }
    public void calibrar() {
        System.out.println("Sensor calibrado");
    }
    public void mostrarUbicacion() {
        System.out.println("Ubicación: " + ubicacion);
    }
}

