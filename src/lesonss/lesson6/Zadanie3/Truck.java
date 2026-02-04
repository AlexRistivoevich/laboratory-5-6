package lesonss.lesson6.Zadanie3;

public class Truck extends Car{
    private int wheelsCount;
    private int maxWeight;

    public Truck (int w, String m, char c, float s, int wheelsCount, int maxWeight) {
        super(w, m, c, s);
        this.wheelsCount = wheelsCount;
        this.maxWeight = maxWeight;
    }
    public void  newHeels (int wheels) {
        this.wheelsCount = wheels;
        System.out.println("Новое количество колес:" + wheelsCount);
    }
}
