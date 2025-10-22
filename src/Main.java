import com.gabriel.cajeros.Cajero;
import com.gabriel.clientes.Cliente;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        List<Cliente> clientesCajero1 = Arrays.asList(
                new Cliente("Marta"),
                new Cliente("Pedro"),
                new Cliente("Gabriel"),
                new Cliente("Kiko"));

        List<Cliente> clientesCajero2 = Arrays.asList(
                new Cliente("Alba"),
                new Cliente("Genova"),
                new Cliente("Lauriano"),
                new Cliente("Pepa"));

        Cajero cajero1 = new Cajero(clientesCajero1, "CajeroUno");
        Cajero cajero2 = new Cajero(clientesCajero2, "CajeroDos");

        System.out.println("Inicio de la simulacion");
        cajero1.start();
        cajero2.start();

        try {
            cajero1.join();
            cajero2.join();
        } catch (InterruptedException ex) {
            System.err.println("Error al iniciar la simulacion " +ex.getMessage());
        }

        System.out.println("Fin de la simulacion");
    }



}