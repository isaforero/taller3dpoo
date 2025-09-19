package aerolinea.persistencia;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import aerolinea.excepciones.PersistenciaException;
import aerolinea.modelo.*;
import java.io.File;
import java.util.*;

public class PersistenciaAerolineaJson implements IPersistenciaAerolinea {
    private final ObjectMapper om = new ObjectMapper().registerModule(new JavaTimeModule());

    @Override
    public void guardar(String ruta, List<Aeropuerto> aeropuertos, List<Avion> aviones,
                        List<Ruta> rutas, List<Vuelo> vuelos) throws PersistenciaException {
        try {
            Map<String,Object> raiz = new HashMap<>();
            raiz.put("aeropuertos", aeropuertos);
            raiz.put("aviones", aviones);
            raiz.put("rutas", rutas);
            raiz.put("vuelos", vuelos);
            om.writerWithDefaultPrettyPrinter().writeValue(new File(ruta), raiz);
        } catch (Exception e) { throw new PersistenciaException("Error guardando JSON", e); }
    }

    @Override
    public CargaAerolinea cargar(String ruta) throws PersistenciaException {
        try {
            Map<String, Object> raiz = om.readValue(new File(ruta), new TypeReference<Map<String,Object>>(){});
            List<Aeropuerto> aeropuertos = castList(raiz.get("aeropuertos"), Aeropuerto.class);
            List<Avion> aviones = castList(raiz.get("aviones"), Avion.class);
            List<Ruta> rutas = castList(raiz.get("rutas"), Ruta.class);
            List<Vuelo> vuelos = castList(raiz.get("vuelos"), Vuelo.class);
            return new CargaAerolinea(aeropuertos, aviones, rutas, vuelos);
        } catch (Exception e) { throw new PersistenciaException("Error cargando JSON", e); }
    }

}