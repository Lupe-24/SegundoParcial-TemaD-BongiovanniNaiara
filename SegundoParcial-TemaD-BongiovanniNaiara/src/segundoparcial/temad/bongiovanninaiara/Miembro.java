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
public class Miembro {

    private int id;
    private String nombre;
    private String puesto;
    private boolean responsable;
    private boolean libre;

    public void ocupar() {
        libre = false;
    }

    public void liberar() {
        libre = true;
    }

    public void asignarResponsable() {
        responsable = true;
    }

    public void quitarResponsabilidad() {
        responsable = false;
    }

    public Miembro(int id, String nombre, String puesto, boolean responsable, boolean libre) {
        this.id = id;
        this.nombre = nombre;
        this.puesto = puesto;
        this.responsable = responsable;
        this.libre = libre;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public boolean isResponsable() {
        return responsable;
    }

    public void setResponsable(boolean responsable) {
        this.responsable = responsable;
    }

    public boolean isLibre() {
        return libre;
    }

    public void setLibre(boolean libre) {
        this.libre = libre;
    }
}
