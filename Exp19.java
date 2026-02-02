class Vehicle {

String brand;

int speed;

Vehicle(String brand, int speed) {

this.brand = brand;

this.speed = speed;

}

void displayInfo() {

System.out.println("Brand: " + brand);

System.out.println("Speed: " + speed + " km/h");

}

}

class Car extends Vehicle {

int numberOfDoors;

Car(String brand, int speed, int numberOfDoors) {

super(brand, speed);

this.numberOfDoors = numberOfDoors;

}

@Override

void displayInfo() {

super.displayInfo();
System.out.println("Number of Doors: " + numberOfDoors);
  }
}
class Bike extends Vehicle {
boolean hasGear;
Bike(String brand, int speed, boolean hasGear) {
super(brand, speed);
this.hasGear = hasGear;
}
@Override
void displayInfo() {
super.displayInfo();
System.out.println("Has Gear: " + (hasGear ? "Yes" : "No"));

}
}

public class Exp19 {

public static void main(String[] args) {

Car car = new Car("Toyota", 180, 4);

Bike bike = new Bike("Hero", 90, true);

System.out.println("Car Details:");

car.displayInfo();

System.out.println("\nBike Details:");

bike.displayInfo();

}

}