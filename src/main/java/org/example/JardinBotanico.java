package org.example;
import java.util.ArrayList;

public class JardinBotanico {
    private ArrayList<Planta> plantas;

    public  JardinBotanico()
    {
        this.plantas = new ArrayList<Planta>();
    }
    public ArrayList<Planta> getPlantas()
    {
        return this.plantas;
    }

    //metodo 1
    public boolean agregarPlanta(Planta planta)
    {
        if (plantaExiste(planta.getNombre()))
        {
            return false;
        }
        plantas.add(planta);
        return true;
    }
    //metodo 2
    public boolean plantaExiste(String nombre)
    {
        for (int i = 0; i < plantas.size(); i++)
        {
            if (plantas.get(i).getNombre().equals(nombre))
            {
                return true;

            }
        }
        return false;
    }
    //metodo 3
    public int contarPlantasBajoUmbral(double umbral)
    {
        int contador = 0;
        for (int i = 0; i < plantas.size(); i++)
        {
            if (plantas.get(i).calcularCrecimiento() < umbral)
            {
                contador++;
            }
        }
        return contador;
    }
    @Override
    public String toString()
    {
        String respuesta = "Total de plantas en el jardin: " + plantas.size();
        return respuesta;
    }
}
