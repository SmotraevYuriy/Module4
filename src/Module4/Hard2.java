package Module4;

import java.util.Scanner;

public class Hard2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите букву координаты слона");
        char bishopChar = scanner.next().charAt(0);
        System.out.println("Введите цифру координаты слона");
        int bishopNumber = scanner.nextInt();
        System.out.println("Введите букву координаты пешки");
        char pawnChar = scanner.next().charAt(0);
        System.out.println("Введите цифру координаты пешки");
        int pawnNumber = scanner.nextInt();
        if (Math.abs(bishopChar - pawnChar) == Math.abs(bishopNumber - pawnNumber)) {
            System.out.println("Клетки находятся на одной диагонали");
        } else {
            System.out.println("Клетки не находятся на одной диагонали");
        }
    }
}
