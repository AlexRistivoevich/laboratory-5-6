package lesonss.lesson6.Zadanie5;

import java.util.Scanner;

public class Bases {
    protected static Scanner scanner = new Scanner(System.in);

    public void getAge() {
        System.out.println("Введи ваш возраст: ");
        int age = scanner.nextInt();
        System.out.println("Ваш возраст: " + age);
    }
    public void getName() {
        System.out.println("Метод родителя для имени");
    }
}
