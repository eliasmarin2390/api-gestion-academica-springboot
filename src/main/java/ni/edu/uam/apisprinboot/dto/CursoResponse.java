package ni.edu.uam.apisprinboot.dto;

public class CursoResponse {

    private Long id;
    private String nombre;
    private String codigo;
    private String descripcion;
    private int cantidadEstudiantes;

    public CursoResponse(Long id, String nombre, String codigo, String descripcion, int cantidadEstudiantes) {
        this.id = id;
        this.nombre = nombre;
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.cantidadEstudiantes = cantidadEstudiantes;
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

    public String getDescripcion() {
        return descripcion;
    }

    public int getCantidadEstudiantes() {
        return cantidadEstudiantes;
    }
}
