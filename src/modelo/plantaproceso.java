/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Camil
 */
public class plantaproceso extends unidadoperativa{
private double capacidadproceso;

    public plantaproceso(double capacidadproceso) {
        this.capacidadproceso = capacidadproceso;
    }

    public plantaproceso(double capacidadproceso, int id, String nombre) {
        super(id, nombre);
        this.capacidadproceso = capacidadproceso;
    }

    public plantaproceso() {
    }

    public double getCapacidadproceso() {
        return capacidadproceso;
    }

    public void setCapacidadproceso(double capacidadproceso) {
        this.capacidadproceso = capacidadproceso;
    }






    @Override
    public void mostrarinformacion() {
        System.out.println("---- Planta de Proceso ----");
        System.out.println(obtenerinformacionbase());
        System.out.println("Capacidad (ton/dia): " + this.capacidadproceso);
        
    }
    
}
