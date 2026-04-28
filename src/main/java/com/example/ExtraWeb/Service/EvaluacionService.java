package com.example.ExtraWeb.Service;

import com.example.ExtraWeb.Dto.EvaluacionRequestDto;
import com.example.ExtraWeb.Dto.EvaluacionResponseDto;
import com.example.ExtraWeb.Entity.Estudiante;
import com.example.ExtraWeb.Entity.Evaluacion;
import com.example.ExtraWeb.Repository.EstudianteRepository;
import com.example.ExtraWeb.Repository.EvaluacionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EvaluacionService {

    private final EstudianteRepository estudianteRepository;
    private final EvaluacionRepository evaluacionRepository;

    public EvaluacionService(EstudianteRepository estudianteRepository, EvaluacionRepository evaluacionRepository) {
        this.estudianteRepository = estudianteRepository;
        this.evaluacionRepository = evaluacionRepository;
    }

    @Transactional
    public EvaluacionResponseDto registrarEvaluacion(EvaluacionRequestDto dto) {
        Estudiante estudiante = estudianteRepository.findByMatricula(dto.getMatricula())
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado con matrícula: " + dto.getMatricula()));

        Evaluacion evaluacion = new Evaluacion();
        evaluacion.setMateria(dto.getMateria());
        evaluacion.setCalificacion(dto.getCalificacion());
        evaluacion.setPeriodo(dto.getPeriodo());
        evaluacion.setEstudiante(estudiante);

        Evaluacion guardada = evaluacionRepository.save(evaluacion);

        EvaluacionResponseDto response = new EvaluacionResponseDto();
        response.setId(guardada.getId());
        response.setMateria(guardada.getMateria());
        response.setCalificacion(guardada.getCalificacion());
        response.setPeriodo(guardada.getPeriodo());
        response.setMatriculaEstudiante(estudiante.getMatricula());
        return response;
    }
}
