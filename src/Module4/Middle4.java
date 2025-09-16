package Module4;

import java.util.Scanner;

public class Middle4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Выберите продукты: кофе, яйца или молоко; введите название через пробел");
        String products = scanner.nextLine();
        switch (products) {
            case ("кофе молоко"): {
                System.out.println("Можно приготовить кофе");
                break;
            }
            case ("молоко кофе"): {
                System.out.println("Можно приготовить кофе");
                break;
            }
            case ("яйца молоко"): {
                System.out.println("Можно приготовить омлет");
                break;
            }
            case ("яйца"): {
                System.out.println("Можно приготовить яичницу");
                break;
            }
            case ("молоко яйца"): {
                System.out.println("Можно приготовить омлет");
                break;
            }
            case ("яйца молоко кофе"): {
                System.out.println("Можно приготовить омлет, яичницу и кофе");
                break;
            }
            case ("яйца кофе молоко"): {
                System.out.println("Можно приготовить омлет, яичницу и кофе");
                break;
            }
            case ("кофе яйца молоко"): {
                System.out.println("Можно приготовить омлет, яичницу и кофе");
                break;
            }
            case ("кофе молоко яйца"): {
                System.out.println("Можно приготовить омлет, яичницу и кофе");
                break;
            }
            case ("молоко яйца кофе"): {
                System.out.println("Можно приготовить омлет, яичницу и кофе");
                break;
            }
            case ("молоко кофе яйца"): {
                System.out.println("Можно приготовить омлет, яичницу и кофе");
                break;
            }
            default: {
                System.out.println("Не корректный ввод или приготовить ничего нельзя");
            }
        }
    }
}
