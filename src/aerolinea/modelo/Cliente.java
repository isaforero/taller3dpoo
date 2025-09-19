package aerolinea.modelo;

public abstract class Cliente {
    protected final String id;
    protected String nombre;

    protected Cliente(String id, String nombre) {
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("id");
        }
        this.id = id;
        this.nombre = nombre;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public abstract String getTipo();
}
