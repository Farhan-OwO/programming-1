import java.util.ArrayList;

class DeliveryCompany {
    ArrayList<OldTruck> oldTrucks;
    ArrayList<NewTruck> newTrucks;

    public DeliveryCompany() {
        oldTrucks = new ArrayList<>();
        newTrucks = new ArrayList<>();

        for (int i = 0; i < 5; i++) {
            oldTrucks.add(new OldTruck());
        }
        for (int i = 0; i < 5; i++) {
            newTrucks.add(new NewTruck());
        }
    }
}

class Truck {
    double fuelEfficiency;
    double fuelCapacity;
    double fuelLevel;

    boolean canMakeDelivery(double deliveryDistance) {
        return false;
    }

    void makeDelivery(double distanceTravelled) {
    }
}

class OldTruck extends Truck {
    OldTruck() {
        fuelEfficiency = 7.2;
        fuelCapacity = 80;
        fuelLevel = fuelCapacity;
    }

    @Override
    boolean canMakeDelivery(double deliveryDistance) {
        return deliveryDistance >= 0
                && deliveryDistance / fuelEfficiency <= fuelLevel;
    }

    @Override
    void makeDelivery(double distanceTravelled) {
        if (canMakeDelivery(distanceTravelled)) {
            fuelLevel -= distanceTravelled / fuelEfficiency;
            System.out.println("Delivery made successfully!");
        } else {
            System.out.println("Not enough fuel or invalid distance.");
        }
    }
}

class NewTruck extends Truck {
    NewTruck() {
        fuelEfficiency = 11.3;
        fuelCapacity = 100;
        fuelLevel = fuelCapacity;
    }

    @Override
    boolean canMakeDelivery(double deliveryDistance) {
        return deliveryDistance >= 0
                && deliveryDistance / fuelEfficiency <= fuelLevel;
    }

    @Override
    void makeDelivery(double distanceTravelled) {
        if (canMakeDelivery(distanceTravelled)) {
            fuelLevel -= distanceTravelled / fuelEfficiency;
            System.out.println("Delivery made successfully!");
        } else {
            System.out.println("Not enough fuel or invalid distance.");
        }
    }
}

public class TestTruck {
    public static void main(String[] args) {
        DeliveryCompany company = new DeliveryCompany();
        System.out.println("Old trucks: " + company.oldTrucks.size());
        System.out.println("New trucks: " + company.newTrucks.size());

        OldTruck oldTruck = company.oldTrucks.get(0);
        NewTruck newTruck = company.newTrucks.get(0);

        oldTruck.makeDelivery(576);
        newTruck.makeDelivery(1130);

        System.out.printf("Old truck used %.2f L%n", oldTruck.fuelCapacity - oldTruck.fuelLevel);
        System.out.printf("New truck used %.2f L%n", newTruck.fuelCapacity - newTruck.fuelLevel);
    }
}