public abstract class Sensor {

    protected String id;
    protected String name;

    public Sensor(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getID() {
        return id;
    }

    public abstract SensorReading read();

    protected abstract double simulate();
}
