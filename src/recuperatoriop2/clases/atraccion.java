/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package recuperatoriop2.clases;
//import java.time;

/**
 *
 * @author Santi
 */
public class atraccion {
    private int idAtraccion;
    private String Nombre;
    private int capacidadMaxima;
    private double costoMantenimiento;
    private double anioInstalacion;
    private fabricante fabricanteAsociado;
    
    public atraccion(int idAtraccion, String Nombre, int capacidadMaxima, 
 double costoMantenimiento,fabricante fabricanteAsociado,  double anioInstalacion){
        this.idAtraccion = idAtraccion;
        this.Nombre = Nombre;
        this.capacidadMaxima = capacidadMaxima;
        this.costoMantenimiento = costoMantenimiento;
        this.fabricanteAsociado = fabricanteAsociado;
        this.anioInstalacion = anioInstalacion;
    }
    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("atraccion:");
        sb.append("id=").append(idAtraccion);
        sb.append(", Nombre=").append(Nombre);
        sb.append(", capacidad de pasajeros=").append(capacidadMaxima);
        sb.append(", Costos de mantenimiento=").append(costoMantenimiento);
        sb.append(", fabricante=").append(fabricanteAsociado);
        sb.append(", anio de instalacion=").append(anioInstalacion);
        sb.append(".");
        return sb.toString();
    }
    public int GetId() {
        return idAtraccion;
    }
    public void SetId (int obj){
        this.idAtraccion = obj;
    }
    public String GetNombre(){
        return Nombre;
    }
    public void SetNombre (String obj){
        this.Nombre = obj;
    }
    public int GetCapacidad(){
        return capacidadMaxima;
    }
    public void SetCapacidad (int obj){
        this.capacidadMaxima = obj;
    }
    public double GetCosto(){
       return costoMantenimiento;
    }
    public void SetCosto (double obj){
        this.costoMantenimiento = obj;
    }
    public fabricante GetFabricante(){
        return fabricanteAsociado;
    }
    public void SetFabricante (fabricante obj){
        this.fabricanteAsociado = obj;
    }
    public double GetAnio(){
        return anioInstalacion;
    }
    public void SetAnio (double obj){
        this.anioInstalacion = obj;
    }
    public boolean Equals(Object obj){
        if (this == obj){
            return true;
        }
        else if (obj == null){
            return false;
        }
        else if (getClass() != obj.getClass()){
            return false;
        }
        else{
            return false;
        }
    }
    
}
