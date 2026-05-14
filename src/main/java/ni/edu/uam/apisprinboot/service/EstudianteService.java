package ni.edu.uam.apisprinboot.service;

import ni.edu.uam.apisprinboot.dto.CursoResumenResponse;
import ni.edu.uam.apisprinboot.dto.EstudianteRequest;
import ni.edu.uam.apisprinboot.dto.EstudianteResponse;
import ni.edu.uam.apisprinboot.entity.Curso;
import ni.edu.uam.apisprinboot.entity.Estudiante;
import ni.edu.uam.apisprinboot.exception.RecursoNoEncontradoException;
import ni.edu.uam.apisprinboot.repository.EstudianteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EstudianteService {

    private final EstudianteRepository estudianteRepository;
    private final CursoService cursoService;

    public EstudianteService(EstudianteRepository estudianteRepository, CursoService cursoService) {
        this.estudianteRepository = estudianteRepository;
        this.cursoService = cursoService;
    }

    @Transactional
    public EstudianteResponse crear(EstudianteRequest request) {
        Curso curso = cursoService.obtenerEntidadPorId(request.getCursoId());
        Estudiante estudiante = new Estudiante(
                request.getNombre(),
                request.getApellido(),
                request.getEmail(),
                request.getEdad(),
                curso
        );
        return convertirAResponse(estudianteRepository.save(estudiante));
    }

    @Transactional(readOnly = true)
    public List<EstudianteResponse> listarTodos() {
        return estudianteRepository.findAll().stream()
                .map(this::convertirAResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public EstudianteResponse buscarPorId(Long id) {
        return convertirAResponse(obtenerEntidadPorId(id));
    }

    @Transactional
    public EstudianteResponse actualizar(Long id, EstudianteRequest request) {
        Estudiante estudiante = obtenerEntidadPorId(id);
        Curso curso = cursoService.obtenerEntidadPorId(request.getCursoId());

        estudiante.setNombre(request.getNombre());
        estudiante.setApellido(request.getApellido());
        estudiante.setEmail(request.getEmail());
        estudiante.setEdad(request.getEdad());
        estudiante.setCurso(curso);

        return convertirAResponse(estudianteRepository.save(estudiante));
    }

    @Transactional
    public void eliminar(Long id) {
        Estudiante estudiante = obtenerEntidadPorId(id);
        estudianteRepository.delete(estudiante);
    }

    private Estudiante obtenerEntidadPorId(Long id) {
        return estudianteRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe un estudiante con id " + id));
    }

    private EstudianteResponse convertirAResponse(Estudiante estudiante) {
        Curso curso = estudiante.getCurso();
        CursoResumenResponse cursoResponse = new CursoResumenResponse(curso.getId(), curso.getNombre(), curso.getCodigo());
        return new EstudianteResponse(
                estudiante.getId(),
                estudiante.getNombre(),
                estudiante.getApellido(),
                estudiante.getEmail(),
                estudiante.getEdad(),
                cursoResponse
        );
    }
}
