import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Vehiculo[] vehiculos = new Vehiculo[4];

        for (int i = 0; i < vehiculos.length; i++) {
            String matricula, marca;
            int velocidadMaxima, tipo;

            System.out.println("Matricula: ");
            matricula = teclado.nextLine();

            System.out.println("Marca: ");
            marca = teclado.nextLine();

            System.out.println("Velocidad maxima: ");
            velocidadMaxima = teclado.nextInt();

            do {
                System.out.println("Elige el tipo de vehiculo: ");
                System.out.println("1. Coche.");
                System.out.println("2. Moto.");
                tipo = teclado.nextInt();
            } while (tipo < 1 || tipo > 2);

            teclado.nextLine();

            if (tipo == 1) {
                System.out.println("Numero de puertas: ");
                int numeroPuertas = teclado.nextInt();
                teclado.nextLine();
                vehiculos[i] = new Coche(matricula, marca, velocidadMaxima, numeroPuertas);
            } else {
                System.out.println("Cilindrada (cc): ");
                int cilindrada = teclado.nextInt();
                teclado.nextLine();
                vehiculos[i] = new Moto(matricula, marca, velocidadMaxima, cilindrada);
            }
        }

        int consumoTotal = 0;

        for (Vehiculo vehiculo : vehiculos) {
            vehiculo.mostrarInformacion();
            consumoTotal += vehiculo.calcularConsumo();
        }

        System.out.println("Consumo total: " + consumoTotal);
        teclado.close();
    }
}
