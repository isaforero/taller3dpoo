package aerolinea.tarifas;

import aerolinea.modelo.*;

public class CalculadoraTemporadaBaja extends CalculadoraTarifas {
    @Override
    public double calcularTarifa(double base, Cliente cliente, Vuelo vuelo) {
        double precio = base;
        if ("CORPORATIVO".equals(cliente.getTipo())) precio *= 0.90;
        return Math.max(0, precio);
    }
}
