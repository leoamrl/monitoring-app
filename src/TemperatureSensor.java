import java.util.Random;

public class TemperatureSensor extends Sensor {

    private double minTemp;
    private double maxTemp;
    private Random random = new Random();

    public TemperatureSensor(String id, String name, double minTemp, double maxTemp) {
        super(id, name);
        this.minTemp = minTemp;
        this.maxTemp = maxTemp;
    }

    @Override
    protected double simulate() {
        return minTemp + (maxTemp - minTemp) * random.nextDouble();
    }

    @Override
    public SensorReading read() {
        double value = simulate();
        return new SensorReading("Temperature", value, "°C");
    }
}
