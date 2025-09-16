package Module4;

import java.util.Scanner;

public class Middle2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите большее число");
        int a = scanner.nextInt();
        System.out.println("Введите меньшее число");
        int b = scanner.nextInt();
        if (a > b) {
            if (a % b == 0) {
                System.out.println("Первое число кратное второму");
            } else {
                System.out.println("Первое число не кратное второму, остаток от деления - " + a % b);
            }
        } else {
            System.out.println("Неверный ввод");
        }

    }
}
