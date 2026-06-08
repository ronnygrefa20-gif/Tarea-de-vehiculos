/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.examplevehiculo;

/**
 *
 * @author Ronny G
 */
public abstract class Vehiculo {
    
    private double Velocidad;
    private double Tiempo;
    private double Eficiencia;

    public Vehiculo(double Velocidad) {
        this.Velocidad = Velocidad;
    }
   
    
    public double getCalcularDistancia (double Velocidad ){
        return Velocidad * 1;
    }
    

    public double getCalcularDistancia( double Velocidad, double Tiempo){
        return Velocidad * Tiempo;
    }
    
    
    public double getCalcularDistancia(double Velocidad , double Tiempo, double Eficiencia ){
        return Velocidad * Tiempo * Eficiencia;
    }
    
    
    public abstract void Transportar();
        
    
}
