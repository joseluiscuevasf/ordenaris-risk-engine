package com.ordenaris.risk.domain.model;


public class RiskRequest {

    private double ingresos;
    private double deuda;
    private int edad;
    private boolean historialBueno;

    // Constructor vacío (necesario para frameworks como Spring)
    public RiskRequest() {
    }

    // Constructor completo
    public RiskRequest(double ingresos, double deuda, int edad, boolean historialBueno) {
        this.ingresos = ingresos;
        this.deuda = deuda;
        this.edad = edad;
        this.historialBueno = historialBueno;
    }

    public double getIngresos() {
        return ingresos;
    }

    public void setIngresos(double ingresos) {
        this.ingresos = ingresos;
    }

    public boolean isHistorialBueno() {
        return historialBueno;
    }

    public void setHistorialBueno(boolean historialBueno) {
        this.historialBueno = historialBueno;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public double getDeuda() {
        return deuda;
    }

    public void setDeuda(double deuda) {
        this.deuda = deuda;
    }
}