package com.mycompany.proyectoamc;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Usuario
 */
public class Controlador {
    

    private String nombre;
    private String version;
    private boolean activo;
    private int capacidad;
    private String fabricante;

    public Controlador(String nombre, String version, boolean activo, int capacidad, String fabricante) {
        this.nombre = nombre;
        this.version = version;
        this.activo = activo;
        this.capacidad = capacidad;
        this.fabricante = fabricante;
    }

    // Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }

    public int getCapacidad() { return capacidad; }
    public void setCapacidad(int capacidad) { this.capacidad = capacidad; }

    public String getFabricante() { return fabricante; }
    public void setFabricante(String fabricante) { this.fabricante = fabricante; }

    // Métodos
    public void iniciar() { activo = true; }
    public void detener() { activo = false; }
    public void procesarDatos() {
        System.out.println("Procesando datos...");
    }
    public void mostrarInfo() {
        System.out.println(nombre + " v" + version);
    }
    public void reiniciar() {
        System.out.println("Sistema reiniciado");
    }
}
