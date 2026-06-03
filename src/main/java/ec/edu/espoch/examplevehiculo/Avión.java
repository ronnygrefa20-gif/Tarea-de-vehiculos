/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.examplevehiculo;

/**
 *
 * @author Ronny G
 */
public class Avión extends Vehiculo{

    public Avión(double Velocidad) {
        super(Velocidad);
    }


    @Override
    public void Transportar() {
         System.out.println("El avión transporta productos grandes o internacionales de forma rápida por aire.");
    }
        
    
}
