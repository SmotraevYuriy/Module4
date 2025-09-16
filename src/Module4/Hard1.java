package Module4;

import java.util.Scanner;

public class Hard1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Для расчета площади прямоугольника введите 1, треугольника - 2, круга - 3");
        int a = scanner.nextInt();
        double b = 0;
        double c = 0;
        double s = 0;
        switch (a) {
            case (1): {
                System.out.println("Введите первую сторону прямоугольника");
                b = scanner.nextDouble();
                System.out.println("Введите вторую сторону прямоугольника");
                c = scanner.nextDouble();
                s = b * c;
                System.out.println("Площадь прямоугольника - " + s);
                break;
            }
            case (2): {
                System.out.println("Введите основание треугольника");
                b = scanner.nextDouble();
                System.out.println("Введите высоту треугольника");
                c = scanner.nextDouble();
                s = (b * c) / 2;
                System.out.println("Площадь треугольника - " + s);
                break;
            }
            case (3): {
                System.out.println("Введите радиус круга");
                b = scanner.nextDouble();
                s = Math.PI * b * b;
                System.out.println("Площадь круга - " + s);
                break;
            }
            default: {
                System.out.println("Не корректный ввод");
            }
        }

    }
}
