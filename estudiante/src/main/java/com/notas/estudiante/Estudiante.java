package com.notas.estudiante;

public class Estudiante {

    private String nombre;
    private double parcial;
    private double finalExamen;
    private double taller1;
    private double taller2;
    private double taller3;
    private double taller4;
    private double definitiva;

    public Estudiante() {}

    public Estudiante(String nombre, double parcial, double finalExamen,
                      double taller1, double taller2, double taller3, double taller4) {
        this.nombre = nombre;
        this.parcial = parcial;
        this.finalExamen = finalExamen;
        this.taller1 = taller1;
        this.taller2 = taller2;
        this.taller3 = taller3;
        this.taller4 = taller4;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public double getParcial() { return parcial; }
    public void setParcial(double parcial) { this.parcial = parcial; }

    public double getFinalExamen() { return finalExamen; }
    public void setFinalExamen(double finalExamen) { this.finalExamen = finalExamen; }

    public double getTaller1() { return taller1; }
    public void setTaller1(double taller1) { this.taller1 = taller1; }

    public double getTaller2() { return taller2; }
    public void setTaller2(double taller2) { this.taller2 = taller2; }

    public double getTaller3() { return taller3; }
    public void setTaller3(double taller3) { this.taller3 = taller3; }

    public double getTaller4() { return taller4; }
    public void setTaller4(double taller4) { this.taller4 = taller4; }

    public double getDefinitiva() { return definitiva; }
    public void setDefinitiva(double definitiva) { this.definitiva = definitiva; }
}