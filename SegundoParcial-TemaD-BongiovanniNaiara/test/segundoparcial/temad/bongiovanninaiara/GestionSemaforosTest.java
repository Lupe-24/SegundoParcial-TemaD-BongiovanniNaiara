/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package segundoparcial.temad.bongiovanninaiara;

import java.time.LocalDateTime;
import org.junit.Test;
import org.junit.Before;
import org.junit.After;

import static org.junit.Assert.*;

/**
 *
 * @author Naiara
 */
public class GestionSemaforosTest {

    private Service service;
    private Semaforo semaforo;
    private Denunciante denunciante;

    @Before
    public void setup() {
        service = new Service();
        semaforo = new Semaforo(1, "Descompuesto", "Av. Illia y San Martin", TipoFaro.SMART_LED);
        denunciante = new Denunciante("Naiara", "naiara@gmail.com");
    }

    @After
    public void teardown() {
        System.out.println("Prueba finalizada correctamente");
    }

    @Test
    public void testComposicionSemaforoLuces() {

        // Se espera que el semáforo cree automáticamente sus 3 luces al momento de construirse
        assertEquals(3, semaforo.getLuces().size());
        // Obtengo la primera luz almacenada
        Luces luzInterna = semaforo.getLuces().get(0);
        // Se espera que la referencia obtenida sea exactamente la misma instancia almacenada dentro de la lista
        assertSame(luzInterna, semaforo.getLuces().get(0));
    }

    @Test(expected = OrdenYaAsignadaException.class, timeout = 400)
    public void testAsignarOrdenDuplicada() {

        // Se crea una denuncia y un denunciante
        Denunciante denunciante = new Denunciante("Naiara", "mail@test.com");
        Denuncia denuncia = new Denuncia(1, LocalDateTime.now(), "Calle A", "Calle B", "No funciona", "Alta", denunciante, semaforo);
        // Se crea la primera orden
        OrdenComposicion orden1 = new OrdenComposicion(1, LocalDateTime.now(), "Reparar foco", denuncia);
        // Se asigna correctamente
        service.asignarOrden(denuncia, orden1);

        // Se crea una segunda orden
        OrdenComposicion orden2 = new OrdenComposicion(2, LocalDateTime.now(), "Segunda reparacion", denuncia);
        // Se espera que lance OrdenYaAsignadaException
        service.asignarOrden(denuncia, orden2);
    }

    @Test
    public void testFinalizarReparacion() {
        // Se crea un equipo
        EquipoControl equipo = new EquipoControl(1, "Semaforos", EstadoEquipo.OCUPADO);
        // Se agregan sus 4 miembros
        equipo.agregarMiembro(1, "Juan", "Tecnico", true, false);
        equipo.agregarMiembro(2, "Ana", "Ayudante", false, false);
        equipo.agregarMiembro(3, "Pedro", "Ayudante", false, false);
        equipo.agregarMiembro(4, "Luis", "Ayudante", false, false);
        // Se crea una denuncia        
        Denunciante denunciante = new Denunciante("Naiara", "mail@test.com");
        Denuncia denuncia = new Denuncia(1, LocalDateTime.now(), "Calle A", "Calle B", "Semaforo apagado", "Alta", denunciante, semaforo);
        // Se crea una orden
        OrdenComposicion orden = new OrdenComposicion(1, LocalDateTime.now(), "Reparacion", denuncia);
        // Se asigna el equipo
        orden.asignarEquipo(equipo);

        // Se simula la finalizacion de la reparacion
        service.finalizarReparacion(orden, LocalDateTime.now());
        // Se espera que la orden quede completada
        assertTrue(orden.isCompletada());

        // Se espera que el equipo quede libre
        assertEquals(EstadoEquipo.LIBRE, equipo.getEstado());

        // Se espera que los 4 miembros queden libres
        for (Miembro m : equipo.getMiembros()) {
            assertTrue(m.isLibre());
        }
    }

    @Test
    public void testPrioridadAlta() {
        // Se crea una denuncia con prioridad Alta
        Denuncia denuncia = new Denuncia(1, LocalDateTime.now(), "Calle A", "Calle B", "Semaforo apagado", "Alta", denunciante, semaforo);
        // Se espera que sea una prioridad valida
        assertTrue(denuncia.esPrioridadValida());
    }

    @Test
    public void testPrioridadMedia() {
        // Se crea una denuncia con prioridad Media
        Denuncia denuncia = new Denuncia(2, LocalDateTime.now(), "Calle A", "Calle B", "Semaforo apagado", "Media", denunciante, semaforo);
        // Se espera que sea una prioridad valida
        assertTrue(denuncia.esPrioridadValida());
    }

    @Test
    public void testPrioridadBaja() {

        // Se crea una denuncia con prioridad Baja
        Denuncia denuncia = new Denuncia(3, LocalDateTime.now(), "Calle A", "Calle B", "Semaforo apagado", "Baja", denunciante, semaforo);
        // Se espera que sea una prioridad valida
        assertTrue(denuncia.esPrioridadValida());
    }

    @Test
    public void testPrioridadInvalida() {
        Denuncia denuncia = new Denuncia(4, LocalDateTime.now(), "Calle A", "Calle B", "Semaforo apagado", "Urgente", denunciante, semaforo);
        // Se espera que NO sea valida
        assertFalse(denuncia.esPrioridadValida());
    }

    @Test
    public void testContarDenunciasSemaforo() {
        // Se crean tres denunciantes
        Denunciante d1 = new Denunciante("Juan", "juan@test.com");
        Denunciante d2 = new Denunciante("Ana", "ana@test.com");
        Denunciante d3 = new Denunciante("Pedro", "pedro@test.com");
        // Se crean tres denuncias para el mismo semaforo
        Denuncia denuncia1 = new Denuncia(1, LocalDateTime.now(), "Calle A", "Calle B", "Luz roja apagada", "Alta", d1, semaforo);
        Denuncia denuncia2 = new Denuncia(2, LocalDateTime.now(), "Calle A", "Calle B", "Luz amarilla apagada", "Media", d2, semaforo);
        Denuncia denuncia3 = new Denuncia(3, LocalDateTime.now(), "Calle A", "Calle B", "Luz verde apagada", "Baja", d3, semaforo);
        // Se agregan las denuncias al semaforo
        semaforo.agregarDenuncia(denuncia1);
        semaforo.agregarDenuncia(denuncia2);
        semaforo.agregarDenuncia(denuncia3);

        // Se espera que el sistema contabilice exactamente 3 denuncias
        assertEquals(3, service.contarDenunciasSemaforo(semaforo));
    }
}
