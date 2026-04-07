import java.util.Random;

public class HumiditySensor extends Sensor {

    private double minHum;
    private double maxHum;
    private Random random = new Random();

    public HumiditySensor(String id, String name, double minHum, double maxHum) {
        super(id, name);
        this.minHum = minHum;
        this.maxHum = maxHum;
    }

    @Override
    protected double simulate() {
        return minHum + (maxHum - minHum) * random.nextDouble();
    }

    @Override
    public SensorReading read() {
        double value = simulate();
        return new SensorReading("Humidity", value, "%");
    }
}
