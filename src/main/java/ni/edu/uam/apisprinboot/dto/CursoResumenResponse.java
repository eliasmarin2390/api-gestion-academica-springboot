package ni.edu.uam.apisprinboot.dto;

public class CursoResumenResponse {

    private Long id;
    private String nombre;
    private String codigo;

    public CursoResumenResponse(Long id, String nombre, String codigo) {
        this.id = id;
        this.nombre = nombre;
        this.codigo = codigo;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCodigo() {
        return codigo;
    }
}
