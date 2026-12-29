class Vehicle {
    int wheelSize;
    int tyreThickness;
    String name;

    public Vehicle(int wheelSize, int tyreThickness, String name) {
        this.wheelSize = wheelSize;
        this.tyreThickness = tyreThickness;
        this.name = name;
    }

    public void showDetails() {
        System.out.println("Vehicle: " + name);
        System.out.println("Wheel Size: " + wheelSize);
        System.out.println("Tyre Thickness: " + tyreThickness);
    }
}


class Truck extends Vehicle {
      private int cargoCapacity;
  
      public Truck(int wheelSize, int tyreThickness, String name, int cargoCapacity) {
          super(wheelSize, tyreThickness, name); // Call the constructor of the Vehicle class
          this.cargoCapacity = cargoCapacity;
      }     
  
      @Override
      public void showDetails() {
          super.showDetails();
          System.out.println("Cargo Capacity: " + cargoCapacity + "kg");
      }

      public void reportWheelSize() {
        // Access wheelSize attribute from parent
        if (this.wheelSize > 10) {
            System.out.println("BIG wheel");
        } else {
            System.out.println("SMALL wheel");
        }
    }

  }

  class Car extends Vehicle {
    int seatingCapacity;

    public Car(int wheelSize, int tyreThickness, String name, int seatingCapacity) {
        super(wheelSize, tyreThickness, name);
        this.seatingCapacity = seatingCapacity;
    }

    public void showDetails() {
        super.showDetails();
        System.out.println("Seating Capacity: " + seatingCapacity);
    }

    
}

public class Mainwa {
    public static void main(String[] args) {
        Car lambo = new Car(16, 2, "Lamborghini Aventador SVJ", 2);
        Truck ford = new Truck(20, 3, "Ford F150 Raptor", 1500);

        lambo.showDetails();
        System.out.println();
        System.out.println();
        ford.showDetails();
    }
}