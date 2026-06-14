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
public class Semaforo {

    private int nro;
    private String estado;
    private String ubicacion;
    private TipoFaro tipoFaro;
    private List<Luces> luces;
    private List<Denuncia> denuncias;
    private List<OrdenComposicion> historialReparaciones;
    private int cuentaRegresiva;

    public Semaforo(int nro, String estado, String ubicacion, TipoFaro tipoFaro) {
        this.nro = nro;
        this.estado = estado;
        this.ubicacion = ubicacion;
        this.tipoFaro = tipoFaro;

        luces = new ArrayList<>();
        denuncias = new ArrayList<>();
        historialReparaciones = new ArrayList<>();

        agregarLuz("L001", "Philips", "LED", "Rojo");
        agregarLuz("L002", "Philips", "LED", "Amarillo");
        agregarLuz("L003", "Philips", "LED", "Verde");

        configurarCuentaRegresiva();
    }

    public void agregarLuz(String nroSerie, String empresa, String tipo, String color) {
        luces.add(new Luces(nroSerie, empresa, tipo, color));
    }

    public void agregarDenuncia(Denuncia denuncia) {
        if (denuncia == null) {
            throw new IllegalArgumentException(
                    "La denuncia no puede ser nula"
            );
        }
        denuncias.add(denuncia);
    }

    public void agregarReparacion(OrdenComposicion orden) {
        if (orden == null) {
            throw new IllegalArgumentException(
                    "La orden no puede ser nula"
            );
        }
        historialReparaciones.add(orden);
    }

    public int cantidadDenuncias() {
        return denuncias.size();
    }

    public int cantidadReparaciones() {
        return historialReparaciones.size();
    }

    public void configurarCuentaRegresiva() {

        if (tipoFaro == TipoFaro.SMART_LED) {
            cuentaRegresiva = 25;
        } else {
            cuentaRegresiva = 0;
        }
    }

    public int getNro() {
        return nro;
    }

    public void setNro(int nro) {
        this.nro = nro;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public TipoFaro getTipoFaro() {
        return tipoFaro;
    }

    public void setTipoFaro(TipoFaro tipoFaro) {
        this.tipoFaro = tipoFaro;
    }

    public List<Luces> getLuces() {
        return luces;
    }

    public void setLuces(List<Luces> luces) {
        this.luces = luces;
    }

    public List<Denuncia> getDenuncias() {
        return denuncias;
    }

    public void setDenuncias(List<Denuncia> denuncias) {
        this.denuncias = denuncias;
    }

    public List<OrdenComposicion> getHistorialReparaciones() {
        return historialReparaciones;
    }

    public void setHistorialReparaciones(List<OrdenComposicion> historialReparaciones) {
        this.historialReparaciones = historialReparaciones;
    }

    public int getCuentaRegresiva() {
        return cuentaRegresiva;
    }

    public void setCuentaRegresiva(int cuentaRegresiva) {
        this.cuentaRegresiva = cuentaRegresiva;
    }

}
