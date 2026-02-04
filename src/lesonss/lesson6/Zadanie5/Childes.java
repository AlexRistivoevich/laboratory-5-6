package lesonss.lesson6.Zadanie5;

 public class Childes extends Bases {
    @Override
    public void getName() {
        System.out.println("Введите ваше имя: ");
        if (scanner.hasNextLine()) scanner.nextLine();
        String name = scanner.nextLine();
        System.out.println("Ваше имя: " + name);
    }
}
