package com.sergio.farmacia.service;


import com.sergio.farmacia.model.Medicamento;
import org.apache.poi.ss.usermodel.*;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@Service
public class ExcelService {

    public List<Medicamento> leerExcel() {

        List<Medicamento> lista = new ArrayList<>();

        try {
            InputStream is = getClass().getClassLoader()
                    .getResourceAsStream("medicamentos.xlsx");

            if (is == null) {
                throw new RuntimeException("No se encontró medicamentos.xlsx");
            }

            Workbook workbook = WorkbookFactory.create(is);
            Sheet sheet = workbook.getSheetAt(0);

            DataFormatter formatter = new DataFormatter();

            for (Row row : sheet) {

                if (row.getRowNum() == 0) continue;

                Medicamento m = new Medicamento();

                // ID
                String idStr = formatter.formatCellValue(row.getCell(0));
                m.setId(Long.parseLong(idStr));

                // nombre
                m.setNombreMedicamento(formatter.formatCellValue(row.getCell(1)));

                // droga
                m.setDroga(formatter.formatCellValue(row.getCell(2)));

                // precio (col 5)
                String precioStr = formatter.formatCellValue(row.getCell(5));
                m.setPrecio(Double.parseDouble(precioStr.replace(",", ".")));

                // stock (col 6)
                String stockStr = formatter.formatCellValue(row.getCell(6));
                m.setStock((int) Double.parseDouble(stockStr.replace(",", ".")));

                lista.add(m);

                System.out.println("Cargado: " + m.getNombreMedicamento());
            }

            workbook.close();

        } catch (Exception e) {
            System.out.println("Error leyendo Excel: " + e.getMessage());
            e.printStackTrace();
        }

        return lista;
    }
}