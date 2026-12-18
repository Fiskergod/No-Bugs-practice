package homework_javaPatterns.adapter.mileSystem;

public class Main {
    static void main(String[] args) {
        MileSystem miles = new MileSystem();

        KilometerSystem kilometers = new MileAdapter(miles);

        System.out.println("Расстояние - " + kilometers.calculateKilometerDistance() + "км.");
    }
}