package ni.edu.uam.apisprinboot.service;

import ni.edu.uam.apisprinboot.dto.CursoRequest;
import ni.edu.uam.apisprinboot.dto.CursoResponse;
import ni.edu.uam.apisprinboot.entity.Curso;
import ni.edu.uam.apisprinboot.exception.RecursoNoEncontradoException;
import ni.edu.uam.apisprinboot.repository.CursoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CursoService {

    private final CursoRepository cursoRepository;

    public CursoService(CursoRepository cursoRepository) {
        this.cursoRepository = cursoRepository;
    }

    @Transactional
    public CursoResponse crear(CursoRequest request) {
        Curso curso = new Curso(request.getNombre(), request.getCodigo(), request.getDescripcion());
        return convertirAResponse(cursoRepository.save(curso));
    }

    @Transactional(readOnly = true)
    public List<CursoResponse> listarTodos() {
        return cursoRepository.findAll().stream()
                .map(this::convertirAResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public CursoResponse buscarPorId(Long id) {
        return convertirAResponse(obtenerEntidadPorId(id));
    }

    @Transactional
    public CursoResponse actualizar(Long id, CursoRequest request) {
        Curso curso = obtenerEntidadPorId(id);
        curso.setNombre(request.getNombre());
        curso.setCodigo(request.getCodigo());
        curso.setDescripcion(request.getDescripcion());
        return convertirAResponse(cursoRepository.save(curso));
    }

    @Transactional
    public void eliminar(Long id) {
        Curso curso = obtenerEntidadPorId(id);
        cursoRepository.delete(curso);
    }

    @Transactional(readOnly = true)
    public Curso obtenerEntidadPorId(Long id) {
        return cursoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe un curso con id " + id));
    }

    private CursoResponse convertirAResponse(Curso curso) {
        return new CursoResponse(
                curso.getId(),
                curso.getNombre(),
                curso.getCodigo(),
                curso.getDescripcion(),
                curso.getEstudiantes().size()
        );
    }
}
