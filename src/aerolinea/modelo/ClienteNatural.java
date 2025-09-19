package aerolinea.modelo;

public class ClienteNatural extends Cliente {
    public ClienteNatural(String id, String nombre) {
        super(id, nombre);
    }

    @Override
    public String getTipo() {
        return "NATURAL";
    }
}
