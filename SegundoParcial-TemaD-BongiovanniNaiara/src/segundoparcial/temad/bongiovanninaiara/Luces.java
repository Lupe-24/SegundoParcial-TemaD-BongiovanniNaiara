/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package segundoparcial.temad.bongiovanninaiara;

/**
 *
 * @author Naiara
 */
public class Luces {
    private String nroSerie;
    private String empresaFabricante;
    private String tipo;
    private String color;

    
    public Luces(String nroSerie, String empresaFabricante, String tipo, String color) {
        this.nroSerie = nroSerie;
        this.empresaFabricante = empresaFabricante;
        this.tipo = tipo;
        this.color = color;
    }

    public String getNroSerie() {
        return nroSerie;
    }

    public void setNroSerie(String nroSerie) {
        this.nroSerie = nroSerie;
    }

    public String getEmpresaFabricante() {
        return empresaFabricante;
    }

    public void setEmpresaFabricante(String empresaFabricante) {
        this.empresaFabricante = empresaFabricante;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

   
    
    
}
