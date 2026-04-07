import java.time.LocalDateTime;

public class SensorReading {

    private String sensorType;
    private double value;
    private String unit;
    private LocalDateTime timestamp;

    public SensorReading(String sensorType, double value, String unit) {
        this.sensorType = sensorType;
        this.value = value;
        this.unit = unit;
        this.timestamp = LocalDateTime.now();
    }

    public String getSensorType() {
        return sensorType;
    }

    public double getValue() {
        return value;
    }

    public String getUnit() {
        return unit;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return sensorType + ": " + value + " " + unit + " (" + timestamp + ")";
    }
}
