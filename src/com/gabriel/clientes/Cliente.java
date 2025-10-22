package com.gabriel.clientes;

import com.sun.jdi.event.ExceptionEvent;

import java.util.logging.Level;
import java.util.logging.Logger;

public class Cliente extends Thread {
    private String nombre;

    public  Cliente(String nombre) {
        this.nombre = nombre;
    }

    public void transicion() {
        System.out.println("Cliente " + this.nombre + " ha  Iniciado Transicion");

        try {
            int tiempoTransicion = (int) (Math.random() * 2000 + 1000);
            Thread.sleep(tiempoTransicion);
        } catch(Exception ex) {
            System.out.println("Error Transicion " + ex.getMessage());
        }

        System.out.println("Cliente " + this.nombre + " ha Finalizado Transicion");

    }

    @Override
    public void run() {
        System.out.println("Cliente " + this.nombre  +"  Va a inciar la transicion");
        try {
            transicion();
        } catch (Exception ex) {
            System.out.println("Error Transicion " + ex.getMessage());
        }
    }

    public String getNombre() {
        return this.nombre;
    }
}
