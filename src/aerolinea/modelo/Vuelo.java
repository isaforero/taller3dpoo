package aerolinea.modelo;

import java.time.LocalDate;
import java.util.*;

public class Vuelo {
    public enum Estado { PROGRAMADO, CERRADO }

    private final String codigo;
    private Ruta ruta;
    private LocalDate fecha;
    private Avion avionAsignado;
    private double precioBase;
    private Estado estado = Estado.PROGRAMADO;
    private final List<Tiquete> tiquetes = new ArrayList<>();

    public Vuelo(String codigo, Ruta ruta, LocalDate fecha, double precioBase) {
        if (codigo == null || codigo.isEmpty()) throw new IllegalArgumentException("codigo");
        this.codigo = codigo; this.ruta = ruta; this.fecha = fecha; this.precioBase = precioBase;
    }
    public String getCodigo() { return codigo; }
    public Ruta getRuta() { return ruta; }
    public LocalDate getFecha() { return fecha; }
    public Avion getAvionAsignado() { return avionAsignado; }
    public double getPrecioBase() { return precioBase; }
    public Estado getEstado() { return estado; }
    public List<Tiquete> getTiquetes() { return Collections.unmodifiableList(tiquetes); }

    public void asignarAvion(Avion avion) { this.avionAsignado = avion; }
    public boolean hayCupos() {
        return avionAsignado == null ? false : tiquetes.size() < avionAsignado.getCapacidad();
    }
    public void cerrarVenta() { this.estado = Estado.CERRADO; }

    	void registrarTiquete(Tiquete t) { tiquetes.add(t); }
}
