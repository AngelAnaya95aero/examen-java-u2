import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner tc = new Scanner(System.in);
        int peso = 0;
        int tipo = 0;
        int fragil = 0;
        int aceptados = 0;
        int rechazados = 0;
        int fragiles = 0;

        double recaudado = 0;
        double masAlto = 0;
        double costo = 0;

        while (true) {
            System.out.print("peso(0 para salir): ");
            peso = tc.nextInt();
            if (peso == 0) break;
            if (peso < 0) {
                System.out.println("invalido");
                continue;
            }

            do {
                System.out.print("Envio (1.Local, 2.Nacional, 3.Express): ");
                tipo = tc.nextInt();
            } while (tipo < 1 || tipo > 3);

            if ((tipo == 1 && peso > 12) || (tipo == 2 && peso > 20) || (tipo == 3 && peso > 5)) {
                System.out.println("Paquete rechazado (excede peso)");
                rechazados++;
                continue;
            }

            if (tipo == 1) {
                costo = 30 + (8 * peso);
            }else if (tipo == 2) {
                costo = 50 + (12 * peso);
            } else {
                costo = 80 + (20 * peso);

            }

            do {
                System.out.print("¿Fragil? (1.Si, 2.No): ");
                fragil = tc.nextInt();
            } while (fragil != 1 && fragil != 2);

            if (fragil == 1) {
                costo += 25;
                fragiles++;
            }

            String nombreTipo = "";
            if (tipo == 1) {
                nombreTipo = "Local";
            }else if (tipo ==2) {
                nombreTipo = "Nacional";
            }else if (tipo ==3) {
                nombreTipo = "Express";
            }



            System.out.println("ACEPTADO");
            System.out.println("Tipo: " + (tipo == 1 ? "Local" : tipo == 2 ? "Nacional" : "Express"));
            System.out.println("Peso: " + peso + " kg | Fragil: " + (fragil == 1 ? "Si" : "No"));
            System.out.println("Total a pagar: $" + costo);
        }

        System.out.println("\n--- FINALES ---");
        System.out.println("Aceptados: " + aceptados + " | Rechazados: " + rechazados + " | Fragiles: " + fragiles);
        System.out.println("Recaudado: $" + recaudado + " | Costo mas alto: $" + masAlto);

        tc.close();
    }
}
