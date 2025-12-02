import Calculos.CalculoEnvio;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        double peso;
        do {
            System.out.print("Ingrese el peso del paquete (kg): ");
            peso = sc.nextDouble();

            if (!CalculoEnvio.validarPeso(peso)) {
                System.out.println("Peso inválido. Debe estar entre 0 y 50 kg.");
            }
        } while (!CalculoEnvio.validarPeso(peso));

        System.out.print("Ingrese la distancia en km: ");
        int km = sc.nextInt();
        while (km <= 0) {
            System.out.print("La distancia debe ser positiva. Intente de nuevo: ");
            km = sc.nextInt();
        }

        sc.nextLine(); // limpiar buffer
        double recargoTipo;
        String tipo;

        do {
            System.out.print("Ingrese tipo de envío (normal, express, prioritario): ");
            tipo = sc.nextLine();
            recargoTipo = CalculoEnvio.calcularRecargoTipo(tipo);

            if (recargoTipo == -1) {
                System.out.println("Tipo inválido. Intente nuevamente.");
            }
        } while (recargoTipo == -1);

        double tarifaBase = CalculoEnvio.calcularTarifaBase(peso);
        double recargoDistancia = CalculoEnvio.calcularRecargoDistancia(km);

        String resumen = CalculoEnvio.generarResumen(tarifaBase, recargoDistancia, recargoTipo);

        System.out.println(resumen);

        sc.close();


    }
}