package org.example;

public class Cactus extends Planta {
    private double resistencia;

    public Cactus(String nombre, int edad, double alturaBase, double resistencia) {
        super(nombre, edad, alturaBase);
        this.resistencia = resistencia;

    }
    public double getResistencia()
    {
        return this.resistencia;
    }
    public void setResistencia(double resistencia)
    {
        this.resistencia = resistencia;
    }
    @Override
    public double calcularCrecimiento()
    {
        double crecimiento = getAlturaBase() + this.resistencia * 0.2;
        return crecimiento;
    }
    @Override
    public String toString()
    {
        return "cactus" + super.toString() +
                "nivel de resistencia: " + resistencia;
    }
}