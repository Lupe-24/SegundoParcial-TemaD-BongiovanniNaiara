/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package segundoparcial.temad.bongiovanninaiara;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Naiara
 */
public class Service {

    private List<Semaforo> semaforos;
    private List<Denunciante> denunciantes;
    private List<Denuncia> denuncias;
    private List<OrdenComposicion> ordenes;
    private List<EquipoControl> equipos;

    public Service() {
        this.semaforos = new ArrayList<>();
        this.denunciantes = new ArrayList<>();
        this.denuncias = new ArrayList<>();
        this.ordenes = new ArrayList<>();
        this.equipos = new ArrayList<>();
    }

    public void registrarDenuncia(Denunciante denunciante, Semaforo semaforo, String problema, String prioridad) {

        Denuncia denuncia = new Denuncia(denuncias.size() + 1, LocalDateTime.now(), "", "", problema, prioridad, denunciante, semaforo);
        denuncias.add(denuncia);
        denunciante.agregarDenuncia(denuncia);
        semaforo.agregarDenuncia(denuncia);
    }

    public void generarOrden(Denuncia denuncia, LocalDateTime fechaProgramada, String detalle) {

        OrdenComposicion orden = new OrdenComposicion(ordenes.size() + 1, fechaProgramada, detalle, denuncia);
        ordenes.add(orden);
        denuncia.asignarOrden(orden);
    }

    public void asignarEquipo(OrdenComposicion orden, EquipoControl equipo) {

        orden.asignarEquipo(equipo);
        equipo.agregarOrden(orden);
        equipo.ocuparEquipo();
    }

    public List<Miembro> miembrosPorEquipo(EquipoControl equipo) {
        return equipo.getMiembros();
    }

    public List<Semaforo> semaforosDescompuestos() {

        List<Semaforo> resultado = new ArrayList<>();

        for (Semaforo s : semaforos) {
            if (s.getEstado().equalsIgnoreCase("Descompuesto")) {
                resultado.add(s);
            }
        }
        return resultado;
    }

    public List<Denuncia> denunciasDelDenunciante(Denunciante denunciante) {

        return denunciante.getListadoDenuncias();
    }

    public List<Denuncia> denunciasSinComponer() {
        List<Denuncia> resultado = new ArrayList<>();

        for (Denuncia d : denuncias) {
            if (!d.tieneOrden()) {
                resultado.add(d);
            }
        }
        return resultado;
    }

    public List<OrdenComposicion> ordenesPorEquipo(EquipoControl equipo) {
        return equipo.getOrdenes();
    }

    public void asignarOrden(Denuncia denuncia, OrdenComposicion orden) {
        if (denuncia.tieneOrden()) {
            throw new OrdenYaAsignadaException("La denuncia ya posee una orden");
        }
        denuncia.asignarOrden(orden);
    }

    public void finalizarReparacion(OrdenComposicion orden, LocalDateTime fecha) {
        orden.registrarReparacion(fecha);
        EquipoControl equipo = orden.getEquipoControl();
        equipo.liberarEquipo();
    }

    public int contarDenunciasSemaforo(Semaforo semaforo) {
        return semaforo.getDenuncias().size();
    }

    public Denunciante buscarDenunciante(String mail) {
        for (Denunciante d : denunciantes) {
            if (d.getMail().equalsIgnoreCase(mail)) {
                return d;
            }
        }
        return null;
    }

    public List<Semaforo> getSemaforos() {
        return semaforos;
    }

    public void setSemaforos(List<Semaforo> semaforos) {
        this.semaforos = semaforos;
    }

    public List<Denunciante> getDenunciantes() {
        return denunciantes;
    }

    public void setDenunciantes(List<Denunciante> denunciantes) {
        this.denunciantes = denunciantes;
    }

    public List<Denuncia> getDenuncias() {
        return denuncias;
    }

    public void setDenuncias(List<Denuncia> denuncias) {
        this.denuncias = denuncias;
    }

    public List<OrdenComposicion> getOrdenes() {
        return ordenes;
    }

    public void setOrdenes(List<OrdenComposicion> ordenes) {
        this.ordenes = ordenes;
    }

    public List<EquipoControl> getEquipos() {
        return equipos;
    }

    public void setEquipos(List<EquipoControl> equipos) {
        this.equipos = equipos;
    }

    

}
