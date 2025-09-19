package aerolinea.modelo;

import java.time.LocalTime;


public class Ruta {
    private final String codigo;
    private Aeropuerto origen;
    private Aeropuerto destino;
    private LocalTime horaSalida;
    private int duracionMin;

    public Ruta(String codigo, Aeropuerto origen, Aeropuerto destino, LocalTime horaSalida, int duracionMin) {
        if (codigo == null || codigo.isEmpty()) throw new IllegalArgumentException("codigo");
        this.codigo = codigo;
        this.origen = origen;
        this.destino = destino;
        this.horaSalida = horaSalida;
        this.duracionMin = duracionMin;
    }
    public String getCodigo() { return codigo; }
    public Aeropuerto getOrigen() { return origen; }
    public Aeropuerto getDestino() { return destino; }
    public LocalTime getHoraSalida() { return horaSalida; }
    public int getDuracionMin() { return duracionMin; }

}
