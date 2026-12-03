/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recuperatoriop2.clases;

/**
 *
 * @author Santi
 */
public class atraccionAcuatica extends atraccion{
    private int profundidadMaxima;
    public atraccionAcuatica ( int profundidadMaxima, int idAtraccion, 
String Nombre, int capacidadMaxima, int costoMantenimiento,
fabricante fabricanteAsociado,double anioInstalacion){
super (idAtraccion, Nombre, capacidadMaxima, costoMantenimiento, 
        fabricanteAsociado, anioInstalacion);
    this.profundidadMaxima = profundidadMaxima;
    }
    public int GetProfundidad(){
        return profundidadMaxima;
    }
    public void setProfundidad(int obj){
        this.profundidadMaxima = obj;
    }
}
