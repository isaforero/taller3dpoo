package aerolinea.modelo;

public class Avion {
    private final String matricula;
    private String modelo;
    private int capacidad;

    public Avion(String matricula, String modelo, int capacidad) {
        if (matricula == null || matricula.isEmpty()) throw new IllegalArgumentException("matricula");
        this.matricula = matricula;
        this.modelo = modelo;
        this.capacidad = capacidad;
    }
    public String getMatricula() { return matricula; }
    public String getModelo() { return modelo; }
    public int getCapacidad() { return capacidad; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    public void setCapacidad(int capacidad) { this.capacidad = capacidad; }

}
