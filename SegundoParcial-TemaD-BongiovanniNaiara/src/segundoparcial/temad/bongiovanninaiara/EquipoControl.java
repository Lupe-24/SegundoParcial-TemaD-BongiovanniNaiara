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
public class EquipoControl {

    private int codigo;
    private String especialidad;
    private EstadoEquipo estado;
    private List<Miembro> miembros;
    private List<OrdenComposicion> ordenes;

    public EquipoControl(int codigo, String especialidad, EstadoEquipo estado) {

        this.codigo = codigo;
        this.especialidad = especialidad;
        this.estado = estado;

        miembros = new ArrayList<>();
        ordenes = new ArrayList<>();
    }

    public void agregarMiembro(int id, String nombre, String puesto, boolean responsable, boolean libre) {
        if (miembros.size() >= 4) {
            throw new IllegalStateException(
                    "El equipo ya posee 4 miembros"
            );
        }
        if (responsable) {
            for (Miembro m : miembros) {
                if (m.isResponsable()) {
                    throw new IllegalArgumentException(
                            "Ya existe un responsable en el equipo"
                    );
                }
            }
        }
        miembros.add(new Miembro(id, nombre, puesto, responsable, libre)
        );

        System.out.println("Quedan libres " + (4 - miembros.size()) + " puestos.");
    }

    public void reemplazarMiembro(Miembro anterior, Miembro nuevo) {

        if (miembros.isEmpty()) {
            throw new IllegalStateException(
                    "El equipo no tiene miembros"
            );
        }

        int posicion = miembros.indexOf(anterior);

        if (posicion == -1) {

            throw new IllegalArgumentException(
                    "Miembro no encontrado"
            );
        }
        miembros.set(posicion, nuevo);
    }

    public void agregarOrden(OrdenComposicion orden) {
        if (orden == null) {
            throw new IllegalArgumentException(
                    "La orden no puede ser nula"
            );
        }
        ordenes.add(orden);
    }

    public Miembro obtenerResponsable() {
        for (Miembro m : miembros) {
            if (m.isResponsable()) {
                return m;
            }
        }

        return null;
    }

    public void ocuparEquipo() {
        this.estado = EstadoEquipo.OCUPADO;
        for (Miembro m : miembros) {
            m.ocupar();
        }
    }

    public void liberarEquipo() {
        this.estado = EstadoEquipo.LIBRE;
        for (Miembro m : miembros) {
            m.liberar();
        }
    }

    public boolean estaLibre() {
        return (estado == EstadoEquipo.LIBRE);
    }

    public boolean estaCompleto() {
        return miembros.size() == 4;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public EstadoEquipo getEstado() {
        return estado;
    }

    public void setEstado(EstadoEquipo estado) {
        this.estado = estado;
    }

    public List<Miembro> getMiembros() {
        return miembros;
    }

    public void setMiembros(List<Miembro> miembros) {
        this.miembros = miembros;
    }

    public List<OrdenComposicion> getOrdenes() {
        return ordenes;
    }

    public void setOrdenes(List<OrdenComposicion> ordenes) {
        this.ordenes = ordenes;
    }

}
