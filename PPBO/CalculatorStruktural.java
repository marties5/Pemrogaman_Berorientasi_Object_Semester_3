import java.util.Scanner;

public class CalculatorStruktural {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan angka pertama: ");
        double angka1 = input.nextDouble();

        System.out.print("Masukkan operator (+, -, *, /): ");
        char operator = input.next().charAt(0);

        System.out.print("Masukkan angka kedua: ");
        double angka2 = input.nextDouble();

        double hasil = hitung(angka1, angka2, operator);

        System.out.println("Hasil: " + hasil);

        input.close();
    }

    public static double hitung(double a, double b, char operator) {
        double hasil = 0;

        if (operator == '+') {
            hasil = a + b;
        } else if (operator == '-') {
            hasil = a - b;
        } else if (operator == '*') {
            hasil = a * b;
        } else if (operator == '/') {
            if (b != 0) {
                hasil = a / b;
            } else {
                System.out.println("Error: Tidak bisa dibagi 0!");
            }
        } else {
            System.out.println("Operator tidak valid!");
        }

        return hasil;
    }
}
