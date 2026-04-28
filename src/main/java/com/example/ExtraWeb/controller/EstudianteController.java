package com.example.ExtraWeb.controller;

import com.example.ExtraWeb.Dto.EstudianteRequestDto;
import com.example.ExtraWeb.Dto.EstudianteResponseDto;
import com.example.ExtraWeb.Service.EstudianteService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/estudiantes")
public class EstudianteController {

    private final EstudianteService estudianteService;

    public EstudianteController(EstudianteService estudianteService) {
        this.estudianteService = estudianteService;
    }

    @PostMapping
    public EstudianteResponseDto registrarEstudiante(@RequestBody EstudianteRequestDto dto) {
        return estudianteService.registrarEstudiante(dto);
    }
}
