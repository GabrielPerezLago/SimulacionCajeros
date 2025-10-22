package com.gabriel.cajeros;

import com.gabriel.clientes.Cliente;

import java.util.List;

public class Cajero extends Thread {
    List<Cliente> clientes;
    String nombreCajero;
    public Cajero(List<Cliente> clientes, String nombreCajero) {
        this.clientes = clientes;
        this.nombreCajero = nombreCajero;
    }

    public void simularCajero(Cliente cliente) {
        System.out.println(cliente.getNombre() +  " Se ha concectado al Cajero");

        cliente.start();

        try  {
            cliente.join();
        } catch (InterruptedException ex) {
            System.out.println("Error al hacer el Cajero " +  ex.getMessage() );
        }

        System.out.println(cliente.getNombre() +  " Se ha desconectado del Cajero ha acabado");
    }

    @Override
    public void run() {
        System.out.println("El cajeri " +  nombreCajero + " se ha conectado, atendera a todos los clientes");

        for  (Cliente cliente : clientes) {
            System.out.println(cliente.getNombre() + "Se va a conectar al cajero");
            simularCajero(cliente);
        }

        System.out.println("El cajero " + nombreCajero + " ha atendido a todos los cliente y se desconecta");

    }


}
