package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        FlorTropical flor1 = new FlorTropical("TropíFlor", 3, 21.5, 20);
        Cactus cactus1 = new Cactus("Menelao", 2, 90.0, 30.0);

        JardinBotanico jardin = new JardinBotanico();

        System.out.println("|-----PLANTAS----|");
        System.out.println(flor1.toString());
        System.out.println("Crecimiento: " + flor1.calcularCrecimiento());
        System.out.println("");
        System.out.println(cactus1.toString());
        System.out.println("Crecimiento: " + cactus1.calcularCrecimiento());

        System.out.println("|-----AGREGANDO PLANTAS A NUESTRO JARDIN----|");
        boolean respuesta1 = jardin.agregarPlanta(flor1);
        if (respuesta1 == true )
        {
            System.out.println("flor: " + flor1.getNombre() + "|-agregado correctamente-|");
        } else {
            System.out.println("Error: No se pudo agregar la flor: " + flor1.getNombre());
        }

        boolean respuesta2 = jardin.agregarPlanta(cactus1);
        if (respuesta2 == true )
        {
            System.out.println("cactus: " + cactus1.getNombre() + "|-agregado correctamente-|");
        } else {
            System.out.println("Error: No se pudo agregar el cactus: " + cactus1.getNombre());
        }
        System.out.println("");

        double umbral = 75.0;
        int total = jardin.contarPlantasBajoUmbral(umbral);

        System.out.println("|----CANTIDAD MENOR AL UMBRAL----|");
        System.out.println("Hay: " + total + " planta | plantas con crecimiento inferior al umbral: " + (int)umbral);

    }
}