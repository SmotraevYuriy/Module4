package Module4;

import java.util.Scanner;

public class Middle1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите первое число");
        double a = scanner.nextDouble();
        System.out.println("Введите второе число");
        double b = scanner.nextDouble();
        System.out.println("Введите третье число");
        double c = scanner.nextDouble();
        double min = 0;
        double mid = 0;
        double max = 0;
        if (a > b & a > c) {
            if (b > c) {
                max = a;
                mid = b;
                min = c;
            } else {
                max = a;
                mid = c;
                min = b;
            }
        }
        if (b > a & b > c) {
            if (a > c) {
                max = b;
                mid = a;
                min = c;
            } else {
                max = b;
                mid = c;
                min = a;
            }
        }
        if (c > b & c > a) {
            if (a > b) {
                max = c;
                mid = a;
                min = b;
            } else {
                max = c;
                mid = b;
                min = a;
            }
        }
        System.out.println("min: " + min);
        System.out.println("mid: " + mid);
        System.out.println("max: " + max);

    }
}
