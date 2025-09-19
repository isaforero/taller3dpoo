package aerolinea.tarifas;

import aerolinea.modelo.*;

public class CalculadoraTemporadaAlta extends CalculadoraTarifas {
    @Override
    public double calcularTarifa(double base, Cliente cliente, Vuelo vuelo) {
        double precio = base * 1.15;
        return Math.max(0, precio);
    }
}
