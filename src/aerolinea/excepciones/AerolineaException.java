package aerolinea.excepciones;

public class AerolineaException extends Exception { public AerolineaException(String m){ super(m);} }

public class EntidadNoExisteException extends AerolineaException {
    public EntidadNoExisteException(String m){ super(m); }
}

public class NegocioException extends AerolineaException {
    public NegocioException(String m){ super(m); }
}

public class PersistenciaException extends AerolineaException {
    public PersistenciaException(String m, Throwable c){ super(m); initCause(c); }
}

}
