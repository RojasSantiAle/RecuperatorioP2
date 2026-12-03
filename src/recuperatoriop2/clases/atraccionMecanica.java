/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recuperatoriop2.clases;

/**
 *
 * @author Santi
 */
public class atraccionMecanica extends atraccion{
    private int velocidadMaxima;
    
    public atraccionMecanica ( int velocidadMaxima, int idAtraccion, 
String Nombre, int capacidadMaxima, int costoMantenimiento,
fabricante fabricanteAsociado,double anioInstalacion){
super (idAtraccion, Nombre, capacidadMaxima, costoMantenimiento, 
fabricanteAsociado, anioInstalacion);
    this.velocidadMaxima = velocidadMaxima;
    }
    public int GetVelocidad(){
        return velocidadMaxima;
    }
    public void setVelocidad(int obj){
        this.velocidadMaxima = obj;
    }
}
 