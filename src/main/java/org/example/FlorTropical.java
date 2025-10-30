package org.example;

public class FlorTropical extends Planta {
    private double humedad;

    public FlorTropical(String nombre, int edad, double alturaBase, double humedad) {
        super(nombre, edad, alturaBase);
        this.humedad = humedad;
    }
    public double getHumedad()
    {
        return this.humedad;
    }
    public void setHumedad(double humedad)
    {
        this.humedad = humedad;
    }

    @Override
    public double calcularCrecimiento()
    {
        double crecimiento = getAlturaBase() + this.humedad * 0.4;
        return crecimiento;
    }
    @Override
    public String toString()
    {
        return  "Flor Tropical" + super.toString() +
                "nivel de humedad: " + this.humedad;
    }
}

