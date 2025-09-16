package Module4;

import java.util.Scanner;

public class Easy2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите число от 1 до 4");
        int a = scanner.nextInt();
        switch (a) {
            case (1) :{
                System.out.println("Зима");
                break;
            }
            case (2) :{
                System.out.println("Весна");
                break;
            }
            case (3) :{
                System.out.println("Лето");
                break;
            }
            case (4) :{
                System.out.println("Осень");
                break;
            }
            default: {
                System.out.println("Не корректный ввод");
            }
        }
    }
}
