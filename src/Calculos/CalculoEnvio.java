package Calculos;

public class CalculoEnvio {
    public static boolean validarPeso(double peso) {
        return peso > 0 && peso <= 50;

    }

    public static double calcularTarifaBase(double peso) {
        if (peso > 0 && peso <= 1) {
            return 5;
        } else if (peso > 1 && peso <= 5) {
            return 10;
        } else if (peso > 5 && peso <= 20) {
            return 20;
        } else if (peso > 20 && peso <= 50) {
            return 50;
        }
        return -1;
    }


    public static double calcularRecargoDistancia(int km) {
        if (km < 10) {
            return 0;
        } else if (km >= 10 && km <= 50) {
            return 5;
        } else if (km > 50 && km <= 200) {
            return 15;
        } else { // más de 200
            return 30;
        }
    }


    public static double calcularRecargoTipo(String tipo) {
        tipo = tipo.toLowerCase();

        if (tipo.equals("normal")) {
            return 0;
        } else if (tipo.equals("express")) {
            return 15;
        } else if (tipo.equals("prioritario")) {
            return 30;
        }

        return -1; // tipo inválido
    }


    public static String generarResumen(double tarifaBase, double recargoDistancia,
                                        double recargoTipo) {

        double total = tarifaBase + recargoDistancia + recargoTipo;

        String separador = "";
        for (int i = 0; i < 30; i++) {
            separador += "-";
        }

        return separador + "\n" +
                "Tarifa base: " + tarifaBase + " USD\n" +
                "Recargo por distancia: " + recargoDistancia + " USD\n" +
                "Recargo por tipo: " + recargoTipo + " USD\n" +
                separador + "\n" +
                "TOTAL FINAL: " + total + " USD\n" +
                separador;
    }
}
