package com.sergio.farmacia.service;

import com.sergio.farmacia.model.Medicamento;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicamentoService {

    private final ExcelService excelService;

    public MedicamentoService(ExcelService excelService) {
        this.excelService = excelService;
    }

    public List<Medicamento> listar() {
        return excelService.leerExcel();
    }

    public Medicamento guardar(Medicamento m) {
        return m;
    }
}