/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package segundoparcial.temad.bongiovanninaiara;

import java.time.LocalDateTime;

/**
 *
 * @author Naiara
 */
public class OrdenComposicion {

    private int nroOrden;
    private LocalDateTime fechaProgramada;
    private LocalDateTime fechaEfectiva;
    private String detalle;
    private Denuncia denuncia;
    private EquipoControl equipoControl;
    private boolean completada;

    public OrdenComposicion(int nroOrden, LocalDateTime fechaProgramada, String detalle, Denuncia denuncia) {

        this.nroOrden = nroOrden;
        this.fechaProgramada = fechaProgramada;
        this.detalle = detalle;
        this.denuncia = denuncia;

        this.fechaEfectiva = null;
        this.completada = false;
    }

    public void asignarEquipo(EquipoControl equipo) {
        if (equipo == null) {
            throw new IllegalArgumentException(
                    "El equipo no puede ser nulo"
            );
        }
        equipoControl = equipo;
    }

    public void registrarReparacion(LocalDateTime fecha) {

        if (fecha == null) {
            throw new IllegalArgumentException(
                    "La fecha no puede ser nula"
            );
        }

        fechaEfectiva = fecha;
        completada = true;
    }

    public boolean estaReparada() {
        return fechaEfectiva != null;
    }

    public int getNroOrden() {
        return nroOrden;
    }

    public void setNroOrden(int nroOrden) {
        this.nroOrden = nroOrden;
    }

    public LocalDateTime getFechaProgramada() {
        return fechaProgramada;
    }

    public void setFechaProgramada(LocalDateTime fechaProgramada) {
        this.fechaProgramada = fechaProgramada;
    }

    public LocalDateTime getFechaEfectiva() {
        return fechaEfectiva;
    }

    public void setFechaEfectiva(LocalDateTime fechaEfectiva) {
        this.fechaEfectiva = fechaEfectiva;
    }

    public String getDetalle() {
        return detalle;
    }

    public void setDetalle(String detalle) {
        this.detalle = detalle;
    }

    public Denuncia getDenuncia() {
        return denuncia;
    }

    public void setDenuncia(Denuncia denuncia) {
        this.denuncia = denuncia;
    }

    public EquipoControl getEquipoControl() {
        return equipoControl;
    }

    public void setEquipoControl(EquipoControl equipoControl) {
        this.equipoControl = equipoControl;
    }

    public boolean isCompletada() {
        return completada;
    }

    public void setCompletada(boolean completada) {
        this.completada = completada;
    }
}
