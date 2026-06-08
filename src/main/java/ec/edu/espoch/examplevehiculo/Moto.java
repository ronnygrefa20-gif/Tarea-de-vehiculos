/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.examplevehiculo;

/**
 *
 * @author Ronny G
 */
public class Moto extends Vehiculo{

    public Moto(double Velocidad) {
        super(Velocidad);
    }



    @Override
    public void Transportar() {
          System.out.println("La moto transporta productos pequenos rapidamente en areas urbanas.");
        
    }
   
}

