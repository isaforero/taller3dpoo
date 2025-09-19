package aerolinea.modelo;

import aerolinea.excepciones.*;
import aerolinea.tarifas.CalculadoraTarifas;
import java.util.*;

public class Aerolinea {
    private final Map<String, Aeropuerto> aeropuertos = new HashMap<>();
    private final Map<String, Avion> aviones = new HashMap<>();
    private final Map<String, Ruta> rutas = new HashMap<>();
    private final Map<String, Vuelo> vuelos = new HashMap<>();
    private CalculadoraTarifas calculadoraTarifas;

    public Aerolinea(CalculadoraTarifas calc) { this.calculadoraTarifas = calc; }

    public void registrar(Aeropuerto a) { aeropuertos.put(a.getCodigo(), a); }
    public void registrar(Avion a) { aviones.put(a.getMatricula(), a); }
    public void registrar(Ruta r) { rutas.put(r.getCodigo(), r); }
    public void registrar(Vuelo v) { vuelos.put(v.getCodigo(), v); }

    public Aeropuerto getAeropuerto(String codigo) throws EntidadNoExisteException {
        Aeropuerto a = aeropuertos.get(codigo);
        if (a == null) throw new EntidadNoExisteException("Aeropuerto " + codigo);
        return a;
    }
    public Avion getAvion(String matricula) throws EntidadNoExisteException {
        Avion a = aviones.get(matricula);
        if (a == null) throw new EntidadNoExisteException("Avion " + matricula);
        return a;
    }
    public Ruta getRuta(String codigo) throws EntidadNoExisteException {
        Ruta r = rutas.get(codigo);
        if (r == null) throw new EntidadNoExisteException("Ruta " + codigo);
        return r;
    }
    public Vuelo getVuelo(String codigo) throws EntidadNoExisteException {
        Vuelo v = vuelos.get(codigo);
        if (v == null) throw new EntidadNoExisteException("Vuelo " + codigo);
        return v;
    }

    public void asignarAvionAVuelo(String matricula, String codVuelo)
            throws EntidadNoExisteException {
        Avion avion = getAvion(matricula);
        Vuelo vuelo = getVuelo(codVuelo);
        vuelo.asignarAvion(avion);
    }

    public Tiquete venderTiquete(String codVuelo, Cliente cliente)
            throws EntidadNoExisteException, NegocioException {
        Vuelo v = getVuelo(codVuelo);
        if (v.getEstado() == Vuelo.Estado.CERRADO) throw new NegocioException("Venta cerrada");
        if (v.getAvionAsignado() == null) throw new NegocioException("Vuelo sin avión");
        if (!v.hayCupos()) throw new NegocioException("Sin cupos");

        double precio = calculadoraTarifas.calcularTarifa(v.getPrecioBase(), cliente, v);
        Tiquete t = new Tiquete(UUID.randomUUID().toString(), v, cliente, precio);
        v.registrarTiquete(t);
        return t;
    }

    public void setCalculadoraTarifas(CalculadoraTarifas c) { this.calculadoraTarifas = c; }
}
