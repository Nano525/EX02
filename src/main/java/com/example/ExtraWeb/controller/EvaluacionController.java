package com.example.ExtraWeb.controller;

import com.example.ExtraWeb.Dto.EvaluacionRequestDto;
import com.example.ExtraWeb.Dto.EvaluacionResponseDto;
import com.example.ExtraWeb.Service.EvaluacionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/evaluaciones")
public class EvaluacionController {

    private final EvaluacionService evaluacionService;

    public EvaluacionController(EvaluacionService evaluacionService) {
        this.evaluacionService = evaluacionService;
    }

    @PostMapping
    public EvaluacionResponseDto registrarEvaluacion(@RequestBody EvaluacionRequestDto dto) {
        return evaluacionService.registrarEvaluacion(dto);
    }
}
