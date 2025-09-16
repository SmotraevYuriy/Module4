package Module4;

import java.util.Scanner;

public class Middle3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите длину первой стороны");
        double side1 = scanner.nextDouble();
        System.out.println("Введите длину второй стороны");
        double side2 = scanner.nextDouble();
        System.out.println("Введите длину третьей стороны");
        double side3 = scanner.nextDouble();
        if (side1 > (side2 + side3)) {
            System.out.println("No");
        } else if (side2 > (side1 + side3)) {
            System.out.println("No");
        } else if (side3 > (side1 + side2)) {
            System.out.println("No");
        } else {
            System.out.println("Yes");
        }
    }
}
