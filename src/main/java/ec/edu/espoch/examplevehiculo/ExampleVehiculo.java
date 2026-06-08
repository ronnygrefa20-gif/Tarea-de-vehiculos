/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ec.edu.espoch.examplevehiculo;

/**
 *
 * @author Ronny G
 */
public class ExampleVehiculo {

    public static void main(String[] args) {
        Vehiculo carro = new Carro(70);
        Vehiculo moto = new Moto(200);
        Vehiculo avión = new Avión(900);

        System.out.println("Distancias de los vehiculos: ");

        System.out.println("Carro: " +carro.getCalcularDistancia(70)+ " km");

        System.out.println("Moto: " + moto.getCalcularDistancia(200, 2)+ " km");

        System.out.println("Avion: " + avión.getCalcularDistancia(900, 3, 0.9)+ " km");

        System.out.println("Transporte: ");

        carro.Transportar();
        moto.Transportar();
        avión.Transportar();
    }
        
    }

