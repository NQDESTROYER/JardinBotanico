package org.example;

public abstract class Planta implements Crecimiento {
    private String nombre;
    private int edad;
    private double alturaBase;

    public Planta(String nombre, int edad, double alturaBase) {
        this.nombre = nombre;
        this.edad = edad;
        this.alturaBase = alturaBase;
    }
    public String getNombre()
    {
        return this.nombre ;
    }
    public int getEdad()
    {
        return this.edad;
    }
    public double getAlturaBase()
    {
        return this.alturaBase;
    }
    public void setNombre(String nombre)
    {
        this.nombre = nombre;
    }
    public void setEdad(int edad)
    {
        this.edad = edad;
    }
    public void setAlturaBase(double alturaBase)
    {
        this.alturaBase = alturaBase;
    }

    @Override
    public String toString()
    {
        return "Nombre: " +  this.nombre + ", Edad: " + this.edad + ", Altura: " + this.alturaBase;
    }
}
