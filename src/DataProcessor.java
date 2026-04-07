import java.util.ArrayList;
import java.util.List;

public class DataProcessor {

    private List<SensorReading> readings = new ArrayList<>();

    public void process(SensorReading reading) {
        readings.add(reading);
        checkAlerts(reading);
    }

    public void checkAlerts(SensorReading r) {

        switch (r.getSensorType()) {
            case "Temperature":
                if (r.getValue() > 30) {
                    System.out.println("ALERTA: Temperatura alta!");
                }
                break;

            case "Humidity":
                if (r.getValue() < 30) {
                    System.out.println("ALERTA: Umidade baixa!");
                }
                break;

            case "Light":
                if (r.getValue() < 100) {
                    System.out.println("ALERTA: Ambiente escuro!");
                }
                break;
        }
    }

    public void printSummary() {
        System.out.println("\nResumo das leituras:");
        for (SensorReading r : readings) {
            System.out.println(r);
        }
    }
}
