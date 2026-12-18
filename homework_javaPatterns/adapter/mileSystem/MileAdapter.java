package homework_javaPatterns.adapter.mileSystem;

public class MileAdapter implements KilometerSystem{
    private MileSystem mileSystem;

    public MileAdapter(MileSystem mileSystem) {
        this.mileSystem = mileSystem;
    }

    @Override
    public double calculateKilometerDistance() {
        return mileSystem.calculateMileDistance() * 1.60934;
    }
}