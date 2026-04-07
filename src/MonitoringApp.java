import java.util.ArrayList;
import java.util.List;

public class MonitoringApp {

    private List<Sensor> sensors = new ArrayList<>();
    private DataProcessor processor = new DataProcessor();
    private boolean running = true;

    public void start(int interval) {

        System.out.println("Iniciando monitoramento...\n");

        while (running) {

            for (Sensor sensor : sensors) {
                SensorReading reading = sensor.read();
                System.out.println(reading);
                processor.process(reading);
            }

            try {
                Thread.sleep(interval);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public void stop() {
        running = false;
    }

    public static void main(String[] args) {

        MonitoringApp app = new MonitoringApp();

        app.sensors.add(new TemperatureSensor("1", "Temp Sensor", 20, 35));
        app.sensors.add(new HumiditySensor("2", "Humidity Sensor", 30, 80));
        app.sensors.add(new LightSensor("3", "Light Sensor", 1000));

        app.start(2000);
    }
}
