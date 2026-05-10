package com.cog;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class PC_B {

    public void iniciar() {

        try {

            // ==========================
            // CONEXION CON PC A
            // ==========================

            Socket conexionA =
                    new Socket("localhost", 5000);

            System.out.println("PC B conectada a PC A");

            BufferedReader entrada =
                    new BufferedReader(
                            new InputStreamReader(
                                    conexionA.getInputStream()));

            StringBuilder contenido =
                    new StringBuilder();

            String linea;

            while ((linea = entrada.readLine()) != null) {

                contenido.append(linea);
                contenido.append("\n");

            }

            System.out.println("Contenido recibido:");
            System.out.println(contenido);

            entrada.close();
            conexionA.close();

            // ==========================
            // CONEXION CON PC C
            // ==========================

            Socket conexionC =
                    new Socket("localhost", 6000);

            System.out.println("PC B conectada a PC C");

            PrintWriter salida =
                    new PrintWriter(
                            conexionC.getOutputStream(),
                            true);

            salida.println(contenido.toString());

            System.out.println("Contenido enviado a PC C");

            salida.close();
            conexionC.close();

        } catch (Exception e) {

            System.out.println("Error PC B: " + e.getMessage());

        }

    }

}