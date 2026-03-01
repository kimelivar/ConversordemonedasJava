package com.conversor;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Conversor {

    private static List<String> historial = new ArrayList<>();

    public static void mostrarMenu() {

            Scanner scanner = new Scanner(System.in);
            int opcion;

            do {
                System.out.println("\n==============================");
                System.out.println("  CONVERSOR DE MONEDAS  ");
                System.out.println("==============================");
                System.out.println("1. USD → PEN");
                System.out.println("2. PEN → USD");
                System.out.println("3. USD → ARS");
                System.out.println("4. USD → BRL");
                System.out.println("5. Ver historial");
                System.out.println("6. Salir");
                System.out.print("Seleccione una opción: ");

                opcion = scanner.nextInt();

                if (opcion >= 1 && opcion <= 4) {
                    System.out.print("Ingrese el monto: ");
                    double monto = scanner.nextDouble();
                    convertir(opcion, monto);

                } else if (opcion == 5) {
                    mostrarHistorial();

                } else if (opcion != 6) {
                    System.out.println(" Opción inválida");
                }

            } while (opcion != 6);

            System.out.println("Programa finalizado");
    }

    public static void convertir(int opcion, double monto) {

        String base = "";
        String destino = "";

        switch (opcion) {
            case 1:
                base = "USD";
                destino = "PEN";
                break;
            case 2:
                base = "PEN";
                destino = "USD";
                break;
            case 3:
                base = "USD";
                destino = "ARS";
                break;
            case 4:
                base = "USD";
                destino = "BRL";
                break;
        }

        double tasa = ApiService.obtenerTasa(base, destino);

        if (tasa == 0) {
            System.out.println("No se pudo obtener la tasa");
            return;
        }

        double resultado = monto * tasa;

        // fecha y hora
        LocalDateTime ahora = LocalDateTime.now();
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        String registro = String.format("[%s] %.2f %s = %.2f %s",
                ahora.format(formato), monto, base, resultado, destino);

        historial.add(registro);

        System.out.println(registro);
    }

    public static void mostrarHistorial() {

        if (historial.isEmpty()) {
            System.out.println(" No hay conversiones registradas.");
            return;
        }

        System.out.println("\n Historial de las conversiones:");
        for (String registro : historial) {
            System.out.println(registro);
        }
    }
}