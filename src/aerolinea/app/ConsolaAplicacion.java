package aerolinea.app;

import aerolinea.modelo.*;
import aerolinea.tarifas.*;

import java.time.*;

public class ConsolaAplicacion {
    public static void main(String[] args) throws Exception {
        var calc = new CalculadoraTemporadaBaja();
        var aerolinea = new Aerolinea(calc);

        var bog = new Aeropuerto("BOG","El Dorado","Bogotá","CO");
        var mde = new Aeropuerto("MDE","JMC","Rionegro","CO");
        aerolinea.registrar(bog); aerolinea.registrar(mde);

        var a320 = new Avion("HK-123","A320",180);
        aerolinea.registrar(a320);

        var ruta = new Ruta("BOG-MDE-0830", bog, mde, LocalTime.of(8,30), 55);
        aerolinea.registrar(ruta);

        var vuelo = new Vuelo("AV123-2025-10-21", ruta, LocalDate.of(2025,10,21), 300_000);
        aerolinea.registrar(vuelo);
        aerolinea.asignarAvionAVuelo(a320.getMatricula(), vuelo.getCodigo());

        var juan = new ClienteNatural("1010","Juan Perez");
        var t = aerolinea.venderTiquete(vuelo.getCodigo(), juan);
        System.out.println("Tiquete vendido: " + t.getCodigo() + " $" + t.getPrecioPagado());
    }
}
