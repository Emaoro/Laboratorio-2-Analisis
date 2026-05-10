package com.cog;

public class Main {

    public static void main(String[] args) {

        // ==========================
        // INICIAR PC A
        // ==========================

        Thread hiloA =
                new Thread(new PC_A());

        hiloA.start();

        // ==========================
        // INICIAR PC C
        // ==========================

        Thread hiloC =
                new Thread(new PC_C());

        hiloC.start();

        try {

            // Espera para iniciar servidores
            Thread.sleep(2000);

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

        // ==========================
        // INICIAR PC B
        // ==========================

        PC_B cliente =
                new PC_B();

        cliente.iniciar();

        System.out.println("Proceso completado");

    }

}