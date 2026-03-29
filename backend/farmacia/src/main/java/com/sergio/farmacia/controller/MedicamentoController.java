package com.sergio.farmacia.controller;

import com.sergio.farmacia.model.Medicamento;
import com.sergio.farmacia.service.MedicamentoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/medicamentos")
public class MedicamentoController {

    private final MedicamentoService service;

    public MedicamentoController(MedicamentoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Medicamento> listar() {
        return service.listar();
    }

    @PostMapping
    public Medicamento guardar(@RequestBody Medicamento m) {
        return service.guardar(m);
    }
}