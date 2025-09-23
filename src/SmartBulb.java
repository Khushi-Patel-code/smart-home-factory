// Abstract class for Smart Bulbs
// stores brand and power for bulbs and provides getters and setters

public abstract class SmartBulb {
    protected String brand;
    protected double power;

    //constructor
    public SmartBulb(String brand) {
        this.brand = brand;
    }

    public String getBrand() {
        return brand;
    }

    public double getPower() {
        return power;
    }

    public void setPower(double power) {
        this.power = power;
    }
}
