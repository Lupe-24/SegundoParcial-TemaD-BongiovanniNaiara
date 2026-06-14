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
public class Denuncia {

    private int codD;
    private LocalDateTime fechaDenuncia;
    private String calleX;
    private String calleY;
    private String problema;
    private String prioridadReparacion;
    private Denunciante denunciante;
    private Semaforo semaforo;
    private OrdenComposicion orden;

    public void asignarOrden(OrdenComposicion orden) {

        if (orden == null) {
            throw new IllegalArgumentException(
                    "La orden no puede ser nula"
            );
        }

        this.orden = orden;
    }

    public boolean tieneOrden() {
        return orden != null;
    }

    public boolean esPrioridadValida() {

        return prioridadReparacion.equalsIgnoreCase("Alta")
                || prioridadReparacion.equalsIgnoreCase("Media")
                || prioridadReparacion.equalsIgnoreCase("Baja");
    }

    public Denuncia(int codD, LocalDateTime fechaDenuncia, String calleX, String calleY, String problema, String prioridadReparacion, Denunciante denunciante, Semaforo semaforo) {
        this.codD = codD;
        this.fechaDenuncia = fechaDenuncia;
        this.calleX = calleX;
        this.calleY = calleY;
        this.problema = problema;
        this.prioridadReparacion = prioridadReparacion;
        this.denunciante = denunciante;
        this.semaforo = semaforo;

    }

    public int getCodD() {
        return codD;
    }

    public void setCodD(int codD) {
        this.codD = codD;
    }

    public LocalDateTime getFechaDenuncia() {
        return fechaDenuncia;
    }

    public void setFechaDenuncia(LocalDateTime fechaDenuncia) {
        this.fechaDenuncia = fechaDenuncia;
    }

    public String getCalleX() {
        return calleX;
    }

    public void setCalleX(String calleX) {
        this.calleX = calleX;
    }

    public String getCalleY() {
        return calleY;
    }

    public void setCalleY(String calleY) {
        this.calleY = calleY;
    }

    public String getProblema() {
        return problema;
    }

    public void setProblema(String problema) {
        this.problema = problema;
    }

    public String getPrioridadReparacion() {
        return prioridadReparacion;
    }

    public void setPrioridadReparacion(String prioridadReparacion) {
        this.prioridadReparacion = prioridadReparacion;
    }

    public Denunciante getDenunciante() {
        return denunciante;
    }

    public void setDenunciante(Denunciante denunciante) {
        this.denunciante = denunciante;
    }

    public Semaforo getSemaforo() {
        return semaforo;
    }

    public void setSemaforo(Semaforo semaforo) {
        this.semaforo = semaforo;
    }

    public OrdenComposicion getOrden() {
        return orden;
    }

    public void setOrden(OrdenComposicion orden) {
        this.orden = orden;
    }
}
