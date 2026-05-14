package ni.edu.uam.apisprinboot.exception;

import java.time.LocalDateTime;
import java.util.Map;

public class ApiError {

    private LocalDateTime fecha;
    private int estado;
    private String mensaje;
    private Map<String, String> errores;

    public ApiError(int estado, String mensaje, Map<String, String> errores) {
        this.fecha = LocalDateTime.now();
        this.estado = estado;
        this.mensaje = mensaje;
        this.errores = errores;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public int getEstado() {
        return estado;
    }

    public String getMensaje() {
        return mensaje;
    }

    public Map<String, String> getErrores() {
        return errores;
    }
}
