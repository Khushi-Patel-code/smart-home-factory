// Abstract factory class for smart devices
// Creates brand-specific bulbs and locks

public abstract class SmartDeviceFactory {

    // Abstract factory methods
    public abstract SmartBulb createBulb();
    public abstract SmartLock createLock();

    // Factory methods
    public void configureBulb(SmartBulb bulb, double power) {
        bulb.setPower(power); // set power using Main logic
    }

    public void configureLock(SmartLock lock, int battery) {
        lock.setBattery(battery); // set battery
    }
}
