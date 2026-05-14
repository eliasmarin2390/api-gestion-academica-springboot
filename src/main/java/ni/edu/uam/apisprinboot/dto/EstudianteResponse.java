package ni.edu.uam.apisprinboot.dto;

public class EstudianteResponse {

    private Long id;
    private String nombre;
    private String apellido;
    private String email;
    private Integer edad;
    private CursoResumenResponse curso;

    public EstudianteResponse(Long id, String nombre, String apellido, String email, Integer edad, CursoResumenResponse curso) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.edad = edad;
        this.curso = curso;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getEmail() {
        return email;
    }

    public Integer getEdad() {
        return edad;
    }

    public CursoResumenResponse getCurso() {
        return curso;
    }
}
