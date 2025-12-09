/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data;
import java.util.ArrayList;
import java.util.List;
import modelo.unidadoperativa;
import modelo.centrocultivo;
import modelo.plantaproceso;


/**
 *
 * @author Camil
 */
public class gestorunidades {
    private List<unidadoperativa> unidades;
    
    
    public gestorunidades(){
       this.unidades=new ArrayList<>();
       cargarunidadesiniciales();
    }
    private void cargarunidadesiniciales(){
        unidades.add(new centrocultivo("Dulce", 102,"CC Puerto Varas "));
        unidades.add(new plantaproceso(400,502,"PP Puerto Montt "));
        unidades.add(new centrocultivo("Sucia", 706," CC Zona Central "));
        unidades.add(new plantaproceso(500,503,"PP Puerto Natales "));
        unidades.add(new centrocultivo("Salada", 106," CC Tongoy"));
        System.out.println("Se cargaron"+ unidades.size()+"unidades operativas");
        
    }   
    public List<unidadoperativa> obtenertodaslasunidades(){
        return this.unidades;
    }
    public void mostrardetalleunidades(){
        System.out.println("----Recorrido Poliformico de Unidades ----");
        for (unidadoperativa unidad : this.unidades){
            unidad.mostrarinformacion();
            System.out.println("-------------------------------------------");
        }
        
    }
}
