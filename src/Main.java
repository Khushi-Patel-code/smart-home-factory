//test driver logic for all example in data.txt
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        String fileName = "data.txt";  //simulated data file (brand, type, value)

        // Create factories for brand A and Brand B
        SmartDeviceFactory brandAFactory = new BrandAFactory(); //directory read from the file
        SmartDeviceFactory brandBFactory = new BrandBFactory();

        System.out.println("===== TEST DRIVER: Smart Device Factory =====\n");

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;

            while ((line = br.readLine()) != null) { //reads each line from data.txt
                String[] parts = line.split(","); // Split brand, type, and value using ','
                String brand = parts[0];
                String type = parts[1];
                double value = Double.parseDouble(parts[2]);

                //choosing the brand name
                SmartDeviceFactory factory = brand.equals("BrandA") ? brandAFactory : brandBFactory;

                // creating based on the type of the device: lock/bulb
                if (type.equalsIgnoreCase("Bulb")) {
                    SmartBulb bulb = factory.createBulb();
                    factory.configureBulb(bulb, value);  // use value from file
                    System.out.println("Brand: " + brand);
                    System.out.println("Device: Smart Bulb");
                    System.out.println("Power: " + bulb.getPower() + " watts");
                } else {
                    SmartLock lock = factory.createLock();
                    factory.configureLock(lock, (int) value);  // use value from file
                    System.out.println("Brand: " + brand);
                    System.out.println("Device: Smart Lock");
                    System.out.println("Battery: " + lock.getBattery() + "%");
                }

                System.out.println("------------------------------");
            }
        } catch (IOException e) {
            e.printStackTrace();  //gives the file read error and prints mssg
        }

        System.out.println("===== TEST DRIVER COMPLETED =====");
    }
}
