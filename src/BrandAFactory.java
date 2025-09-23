// Concrete factory for Brand A smart devices
// Extends the SmartDeviceFactory to create Brand A devices

public class BrandAFactory extends SmartDeviceFactory {

    //Constructor
    public BrandAFactory() {
        super();
    }

    //Factory methods
    @Override
    public SmartBulb createBulb() {
        return new BrandABulb();
    }

    @Override
    public SmartLock createLock() {
        return new BrandALock();
    }
}
