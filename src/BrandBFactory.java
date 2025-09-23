// Concrete factory for Brand B smart devices
// Extends the SmartDeviceFactory to create Brand B devices

public class BrandBFactory extends SmartDeviceFactory {

    //constructor
    public BrandBFactory() {
        super();
    }

    //Factory methods
    @Override
    public SmartBulb createBulb() {
        return new BrandBBulb();
    }

    @Override
    public SmartLock createLock() {
        return new BrandBLock();
    }
}
