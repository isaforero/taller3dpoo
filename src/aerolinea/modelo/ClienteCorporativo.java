package aerolinea.modelo;

public class ClienteCorporativo extends Cliente {
    private String razonSocial;

    public ClienteCorporativo(String id, String nombre, String razonSocial) {
        super(id, nombre);
        this.razonSocial = razonSocial;
    }

    public String getRazonSocial() { return razonSocial; }

    @Override
    public String getTipo() {
        return "CORPORATIVO";
    }
}
