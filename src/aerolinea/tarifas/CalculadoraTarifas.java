package aerolinea.tarifas;

import aerolinea.modelo.*;


public abstract class CalculadoraTarifas {
    public abstract double calcularTarifa(double precioBase, Cliente cliente, Vuelo vuelo);


}
