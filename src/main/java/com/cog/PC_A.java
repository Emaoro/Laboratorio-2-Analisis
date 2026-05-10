package com.cog;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class PC_A implements Runnable {

    @Override
    public void run() {

        try {

            ServerSocket servidor =
                    new ServerSocket(5000);

            System.out.println("PC A esperando conexion");

            Socket conexionCliente =
                    servidor.accept();

            System.out.println("PC B conectada a PC A");

            BufferedReader lectorArchivo =
                    new BufferedReader(
                            new FileReader("origen.txt"));

            PrintWriter salida =
                    new PrintWriter(
                            conexionCliente.getOutputStream(),
                            true);

            String linea;

            while ((linea = lectorArchivo.readLine()) != null) {

                salida.println(linea);

            }

            System.out.println("PC A envio archivo");

            lectorArchivo.close();
            salida.close();
            conexionCliente.close();
            servidor.close();

        } catch (Exception e) {

            System.out.println("Error PC A: " + e.getMessage());

        }

    }

}