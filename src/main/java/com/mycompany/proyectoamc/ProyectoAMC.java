/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.proyectoamc;

/**
 *
 * @author Usuario
 */
public class ProyectoAMC {

    public static void main(String[] args) {

        // Crear objetos (3 objs)
        Motor motor1 = new Motor("Eléctrico", 150, 220.0, false, "Siemens");
        Sensor sensor1 = new Sensor("Temperatura", 36.5, "°C", true, "Motor");
        Controlador controlador1 = new Controlador("PLC", "1.0", true, 500, "ABB");

        // Imprimir 1 atributo de cada objeto
        System.out.println(motor1.getMarca());
        System.out.println(sensor1.getTipo());
        System.out.println(controlador1.getNombre());
    }
}

