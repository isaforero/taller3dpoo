package aerolinea.modelo;

public class Aeropuerto {
    private final String codigo;
    private String nombre;
    private String ciudad;
    private String pais;

    public Aeropuerto(String codigo, String nombre, String ciudad, String pais) {
        if (codigo == null || codigo.isEmpty()) throw new IllegalArgumentException("codigo");
        this.codigo = codigo;
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.pais = pais;
    }
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getCiudad() { return ciudad; }
    public String getPais() { return pais; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }
    public void setPais(String pais) { this.pais = pais; }

    @Override public String toString() { return codigo + " - " + nombre; }
}

