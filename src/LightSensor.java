import java.util.Random;

public class LightSensor extends Sensor {

    private int maxLux;
    private Random random = new Random();

    public LightSensor(String id, String name, int maxLux) {
        super(id, name);
        this.maxLux = maxLux;
    }

    @Override
    protected double simulate() {
        return random.nextInt(maxLux);
    }

    @Override
    public SensorReading read() {
        double value = simulate();
        return new SensorReading("Light", value, "lux");
    }
}
