package lesonss.lesson6;

import lesonss.lesson6.Zadanie1and2.Client;
import lesonss.lesson6.Zadanie3.Truck;
import lesonss.lesson6.Zadanie4.Child;
import lesonss.lesson6.Zadanie5.Childes;

public class Main {
    public static void main(String[] args) {
        Client client = new Client ("Александр", "Ристивоевич", "СберБанк");
        client.displayInfo();

        Truck myTruck = new Truck(50, "BMW", 'R', 90.5f, 4, 1500);
        myTruck.outPut();
        myTruck.newHeels(10);

        System.out.println("Введите число: ");
        Child childObject = new Child();
        childObject.printParentNumber();

        Childes user = new Childes();
        user.getAge();
        user.getName();
    }
}
