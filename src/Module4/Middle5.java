package Module4;

import java.util.Scanner;

public class Middle5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите a");
        double a = scanner.nextDouble();
        System.out.println("Введите b");
        double b = scanner.nextDouble();
        System.out.println("Введите c");
        double c = scanner.nextDouble();
        double D = (b * b) -(4 * a * c);
        if (D > 0) {
            System.out.println("Уравнение имеет действительные корни");
        } else {
            System.out.println("Уравнение не имеет действительных корней");
        }
    }
}
