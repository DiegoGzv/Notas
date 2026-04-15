package com.notas.estudiante;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EstudianteService {

    private List<Estudiante> lista = new ArrayList<>();

    public void guardar(Estudiante estudiante) {

        if (!notaValida(estudiante.getParcial()) ||
            !notaValida(estudiante.getFinalExamen()) ||
            !notaValida(estudiante.getTaller1()) ||
            !notaValida(estudiante.getTaller2()) ||
            !notaValida(estudiante.getTaller3()) ||
            !notaValida(estudiante.getTaller4())) {

            throw new IllegalArgumentException("Las notas deben estar entre 0 y 5");
        }

        double definitiva =
                (estudiante.getParcial() * 0.20) +
                (estudiante.getFinalExamen() * 0.20) +
                (estudiante.getTaller1() * 0.15) +
                (estudiante.getTaller2() * 0.15) +
                (estudiante.getTaller3() * 0.15) +
                (estudiante.getTaller4() * 0.15);

        definitiva = Math.round(definitiva * 10.0) / 10.0;

        estudiante.setDefinitiva(definitiva);

        lista.add(estudiante);
    }

    public List<Estudiante> listar() {
        return lista;
    }

    private boolean notaValida(double nota) {
        return nota >= 0 && nota <= 5;
    }
}