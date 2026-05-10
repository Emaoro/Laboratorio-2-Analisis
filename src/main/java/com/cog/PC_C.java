package com.cog;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class PC_C implements Runnable {

    @Override
    public void run() {

        try {

            ServerSocket servidor =
                    new ServerSocket(6000);

            System.out.println("PC C esperando datos");

            Socket conexionCliente =
                    servidor.accept();

            System.out.println("PC B conectada a PC C");

            BufferedReader entrada =
                    new BufferedReader(
                            new InputStreamReader(
                                    conexionCliente.getInputStream()));

            BufferedWriter escritor =
                    new BufferedWriter(
                            new FileWriter("destino.txt"));

            String linea;

            while ((linea = entrada.readLine()) != null) {

                escritor.write(linea);
                escritor.newLine();

            }

            System.out.println("Archivo destino.txt creado");

            escritor.close();
            entrada.close();
            conexionCliente.close();
            servidor.close();

        } catch (Exception e) {

            System.out.println("Error PC C: " + e.getMessage());

        }

    }

}