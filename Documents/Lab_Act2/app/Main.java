 package app;

import contracts.Serviceable;
import devices.Printer;
import vehicles.Vehicle;
import vehicles.Car;
import vehicles.Motorcycle;
import vehicles.Truck;

public class Main {
   public static void printDetails(Vehicle vehicle) {
      vehicle.displayInfo();
   }
   
   public static void printAction (Vehicle vehicle) {
      vehicle.moveForward();
      vehicle.moveBackward();
      vehicle.moveLeft();
      vehicle.moveRight();
   }

   public static void performService(Serviceable item) {
      item.service();
   }
      
   public static void main(String[] args) {
   
      
      Vehicle vehicle = new Car("Toyota", "Corolla", 2023, 4);
      System.out.println();
      vehicle.displayInfo();
  
      vehicle = new Motorcycle("Honda", "Click 125i", 2024, "Automatic");
      System.out.println();
      vehicle.displayInfo();
        
      vehicle = new Truck("Ford", "F-150 Raptor", 2022, 6);
      System.out.println();
      vehicle.displayInfo();
     
      System.out.println("\n=== 2. Method Parameter ===");
      Car car = new Car("Nissan", "GT-R", 2025, 2);
      Motorcycle motor = new Motorcycle("Kawasaki", "Ninja 400", 2023, "Manual");
      Truck truck = new Truck("Isuzu", "Elf", 2021, 4);
      
      printDetails(car);
      System.out.println();
      printDetails(motor);
      System.out.println();
      printDetails(truck);
      
      System.out.println("\n=== 3. Polymorphic Array ===");
      
      Vehicle[] vehicles = {
         new Car("Mitsubishi", "Montero Sport", 2024, 7),
         new Motorcycle("Suzuki", "Raider R150", 2023, "Manual"),
         new Truck("Hino", "Dutro", 2020, 4)
      };
      
      for(Vehicle currentVehicle : vehicles) {
         printDetails(currentVehicle);
         printAction(currentVehicle);
         System.out.println();
      }

      
      System.out.println("=== 4. Interface Array ===");
      
      Printer printer = new Printer();

      
      Serviceable[] serviceItems = { car, motor, truck, printer };
      
      for (Serviceable item : serviceItems) {
         performService(item);
      }
   }
}