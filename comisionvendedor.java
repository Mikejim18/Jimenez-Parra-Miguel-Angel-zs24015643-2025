import java.util.Scanner;

public class comisionvendedor {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        double comisionTotal = 0;

        for (int i = 1; i <= 4; i++) {
            System.out.println("Ingrese el valor de la venta " + i + ": ");
            double valorVenta = leer.nextDouble();

            if (valorVenta <= 10000000) {
                comisionTotal += valorVenta * 0.02;
            } else if (valorVenta < 15000000) {
                comisionTotal += valorVenta * 0.04;
            } else {
                comisionTotal += valorVenta * 0.10;
            }
        }

        leer.close();
        System.out.println("La comisión total del vendedor es: $" + comisionTotal);
    }
}