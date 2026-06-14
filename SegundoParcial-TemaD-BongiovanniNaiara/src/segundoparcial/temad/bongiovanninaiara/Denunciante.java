/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package segundoparcial.temad.bongiovanninaiara;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Naiara
 */
public class Denunciante {

    private String nombre;
    private String mail;
    private List<Denuncia> listadoDenuncias;

    public Denunciante(String nombre, String mail) {
        this.nombre = nombre;
        this.mail = mail;

        listadoDenuncias = new ArrayList<>();
    }

    public void agregarDenuncia(Denuncia denuncia) {

        if (denuncia == null) {
            throw new IllegalArgumentException(
                    "La denuncia no puede ser nula"
            );
        }

        listadoDenuncias.add(denuncia);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public List<Denuncia> getListadoDenuncias() {
        return listadoDenuncias;
    }

    public void setListadoDenuncias(List<Denuncia> listadoDenuncias) {
        this.listadoDenuncias = listadoDenuncias;
    }

}
