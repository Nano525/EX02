package com.example.ExtraWeb.Service;

import com.example.ExtraWeb.Dto.EstudianteRequestDto;
import com.example.ExtraWeb.Dto.EstudianteResponseDto;
import com.example.ExtraWeb.Entity.Estudiante;
import com.example.ExtraWeb.Entity.Perfil;
import com.example.ExtraWeb.Repository.EstudianteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EstudianteService {

    private final EstudianteRepository estudianteRepository;

    public EstudianteService(EstudianteRepository estudianteRepository) {
        this.estudianteRepository = estudianteRepository;
    }

    @Transactional
    public EstudianteResponseDto registrarEstudiante(EstudianteRequestDto dto) {
        Perfil perfil = new Perfil();

        Estudiante estudiante = new Estudiante();
        estudiante.setMatricula(dto.getMatricula());
        estudiante.setNombre(dto.getNombre());
        estudiante.setCarrera(dto.getCarrera());
        estudiante.setPerfil(perfil);

        Estudiante guardado = estudianteRepository.save(estudiante);

        EstudianteResponseDto response = new EstudianteResponseDto();
        response.setId(guardado.getId());
        response.setMatricula(guardado.getMatricula());
        response.setNombre(guardado.getNombre());
        response.setCarrera(guardado.getCarrera());
        return response;
    }
}
