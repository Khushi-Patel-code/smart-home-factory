// Abstract class for Smart Locks
// stores brand and battery for locks and provides getters and setters

public abstract class SmartLock {
    protected String brand;
    protected int battery;

    //constructor
    public SmartLock(String brand) {
        this.brand = brand;
    }

    public String getBrand() {
        return brand;
    }

    public int getBattery() {
        return battery;
    }

    public void setBattery(int battery) {
        this.battery = battery;
    }
}
