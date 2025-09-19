package aerolinea.persistencia;

import aerolinea.modelo.*;
import aerolinea.excepciones.PersistenciaException;
import java.util.List;

public interface IPersistenciaAerolinea {
    void guardar(String rutaArchivo, List<Aeropuerto> aeropuertos, List<Avion> aviones,
                 List<Ruta> rutas, List<Vuelo> vuelos) throws PersistenciaException;

    CargaAerolinea cargar(String rutaArchivo) throws PersistenciaException;

    class CargaAerolinea {
        public final List<Aeropuerto> aeropuertos;
        public final List<Avion> aviones;
        public final List<Ruta> rutas;
        public final List<Vuelo> vuelos;
        public CargaAerolinea(List<Aeropuerto> a, List<Avion> v, List<Ruta> r, List<Vuelo> vu){
            this.aeropuertos=a; this.aviones=v; this.rutas=r; this.vuelos=vu;
        }
    }
}
