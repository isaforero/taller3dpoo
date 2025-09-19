package aerolinea.modelo;

public class Tiquete {
    private final String codigo;
    private final Vuelo vuelo;
    private final Cliente cliente;
    private final double precioPagado;

    public Tiquete(String codigo, Vuelo vuelo, Cliente cliente, double precioPagado) {
        this.codigo = codigo; this.vuelo = vuelo; this.cliente = cliente; this.precioPagado = precioPagado;
    }
    public String getCodigo() { return codigo; }
    public Vuelo getVuelo() { return vuelo; }
    public Cliente getCliente() { return cliente; }
    public double getPrecioPagado() { return precioPagado; }
}
