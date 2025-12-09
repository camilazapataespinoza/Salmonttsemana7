/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Camil
 */
public class centrocultivo extends unidadoperativa {
    private String tipoagua;

    public centrocultivo(String tipoagua) {
        this.tipoagua = tipoagua;
    }

    public centrocultivo(String tipoagua, int id, String nombre) {
        super(id, nombre);
        this.tipoagua = tipoagua;
    }

    public centrocultivo() {
    }

    public String getTipoagua() {
        return tipoagua;
    }

    public void setTipoagua(String tipoagua) {
        this.tipoagua = tipoagua;
    }
    @Override
    public void mostrarinformacion(){
        System.out.println("-----centro de cultivo-----");
        System.out.println(obtenerinformacionbase());
        System.out.println("Tipo de Agua:"+ this.tipoagua);
        
    }
    
}
