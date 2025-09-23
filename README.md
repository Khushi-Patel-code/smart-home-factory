# Smart Device Factory🏠💡🔒

## Project Overview
This project demonstrates the **Abstract Factory** and **Factory Method** design patterns in Java to create **smart home devices** for multiple brands. The program can generate **Smart Bulbs** and **Smart Locks** for **Brand A** and **Brand B**.  

Each device’s usage values—**power for bulbs** and **battery for locks**—are dynamically read from a **data.txt file**, simulating an external database.  

A **test driver** (`Main.java`) iterates through all devices in the data file and prints their details to the console for the user.

## Features✨
- Abstract Factory patterns are used for creating brand-specific devices.  
- Factory Method patterns are used to configure **power** and **battery** after device creation.  
- Supports multiple brands: Brand A and Brand B.  
- Reads and configures device information from `data.txt`.  
- Demonstrates device creation using a **test driver**(`Main.java`)  
- Includes UML diagram showing class hierarchy and relationships.


## Repository Structure📂
```
SmartDeviceFactory/
|
|————images/
| |———Output
| | |——TestDriverOutput1.png
| | |——TestDriverOutput2.png
| |———UML
| | |——SmartDeviceFactory UML  #UML diagram in Visual Paradigm
|
|————out/production/test/
| |——BrandABulb.class
| |——BrandBBulb.class
| |——BrandALock.class
| |——BrandBLock.class
| |——BrandAFactory.class
| |——BrandBFactory.class
| |——Main.class  
| |——SmartBulb.class
| |——SmartLock.class
| |——SmartDeviceFactory.class
| |——SmartDeviceFactory_test.iml
|
|————src/
| |——BrandABulb.java
| |——BrandBBulb.java
| |——BrandALock.java
| |——BrandBLock.java
| |——BrandAFactory.java
| |——BrandBFactory.java
| |——Main.java  #Test Driver
| |——SmartBulb.java
| |——SmartLock.java
| |——SmartDeviceFactory.java
| |——SmartDeviceFactory_test.iml
|
|————.gitignore
|————README.md
|————data.txt  # Simulated database for power/battery values
|————test.iml
```

## Usage ▶️
1. Clone the repository:
```bash
git clone https://github.com/Khushi-Patel-code/SmartDeviceFactory
```
2. Open the project in **IntelliJ IDEA**. 
3. Run **Main.java** from the `src` folder.
4. The program reads data from **data.txt** and prints each device’s:
   - Brand 🏷️
   - Device type
   - Power (watts) or Battery (%) 🔋
  
## Test Driver 💻
`Main.java` file demonstrates the functionality of the **Smart Device Factory** by reading all examples from `data.txt` and creating brand-specific devices.  

### Key Points 🔑
- Iterates through each line in `data.txt`.
- Automatically selects the correct factory for the brand:
  - `BrandAFactory` for Brand A devices.
  - `BrandBFactory` for Brand B devices.
- Creates and configures each device using **Factory Method patterns**.
- Prints the properties for each device in the below format:
  ```
  Brand: BrandA
  Device: Smart Bulb
  Power: 10.0 watts
  ```
## Test Driver Output 📊
  Screen dump of the output while testing the code by running `Main.java`. <br>
  <img src="Images/Output/TestDriverOutput1.png" alt="Test Driver Output 1" width="500"/>
  <img src="Images/Output/TestDriverOutput2.png" alt="Test Driver Output 2" width="500"/>
  
## UML Diagram 📝
  The following diagram represents the **Smart Device Factory** design:
  - Shows the abstract factory `SmartDeviceFactory` and its concrete factories for Brand A and Brand B.
  - Shows the inheritance of `SmartBulb` and `SmartLock` classes by brand-specific devices.
  - Shows the relationships and the use of factory methods to configure device power and battery.

  <img src="Images/UML/SmartDeviceFactory UML.png" alt="Smart Device Factory UML" />

## Group Info 👥
  **Group: 27**
  
| Name   | Student ID |
| ------------- | ------------- |
| Khushi Patel  | 100940709  |
| Prabhnoor Saini | 100946515 |
| Hadia Ali  | 100876605  |

## License 📄
This project is for educational purposes and does not have a commercial license.
