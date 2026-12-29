import java.util.Scanner;

public class Project {
    public static void main(String[] args) {

        MainCourse grilledChicken = new MainCourse("Grilled Chicken", 12.99, 10);
        Dessert chocolateCake = new Dessert("Chocolate Cake", 5.99, 5);
        chef chef = new chef("John", 20);

        System.out.println("welcome to farhans resturant");
        System.out.println(grilledChicken);
        System.out.println(chocolateCake);
        System.out.println(chef);

        double bill =0;
        int choice =-1;
        while (choice != 0) {

            System.out.println();
            System.out.println("1. Grilled Chicken");
            System.out.println("2. Chocolate Cake");
            System.out.println("0. Finish");
            System.out.print("Enter your choice: ");
            choice = In.nextInt();

            if (choice == 1 || choice == 2) {
                MenuItem item = grilledChicken;
                int stock = grilledChicken.getServingsLeft();
 
                if (choice == 2) {
                    item = chocolateCake;
                    stock = chocolateCake.getScoopsLeft();
                }
 
                System.out.print("How many? ");
                int quantity = In.nextInt();
 
                if (quantity <= 0 || quantity > stock) {
                    System.out.println("Sorry, we cannot make that many.");
                } else {
                    double total = item.getTotalPrice(quantity);
                    System.out.println("Cost: $" + total);
                    System.out.print("Confirm? (1 = yes, 2 = no): ");
 
                    if (In.nextInt() == 1) {
                        item.serve(quantity);
                        chef.completeOrder();
                        bill = bill + total;
                    } else {
                        System.out.println("Order cancelled.");
                    }
                }
            } else if (choice != 0) {
                System.out.println("Invalid choice.");
            }
        }
 
        System.out.println();
        System.out.println("Your total bill is $" + bill);
 
        if (chef.hasReachedTarget()) {
            System.out.println("Chef " + chef.getName() + " reached the target of 3 orders!");
        }
 
        System.out.println(grilledChicken);
        System.out.println(chocolateCake);
        System.out.println(chef);
                
    }
}


class MenuItem {

    private String name;
    private double price;

    public MenuItem(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getTotalPrice(int quantity) {
        return price * quantity;
    }

    public void serve(int quantity) {
        System.out.println("Serving " + quantity + " " + name);
    }

    public String toString() {
        return "MenuItem [name=" + name + ", price=" + price + "]";
    }
}

class MainCourse extends MenuItem {

    private int servingsLeft;

    public MainCourse(String name, double price, int servingsLeft) {
        super(name, price);
        this.servingsLeft = servingsLeft;
    }

    public int getServingsLeft() {
        return servingsLeft;
    }

    public void setServingsLeft(int servingsLeft) {
        this.servingsLeft = servingsLeft;
    }

    @Override
    public double getTotalPrice(int quantity) {
    double totalPrice = getPrice() * quantity;

        if (quantity >= 3) {
            totalPrice = totalPrice -5;
        }
        return totalPrice;
    }


    @Override
    public void serve(int quantity) {
        servingsLeft -= quantity;
        System.out.println("Serving " + quantity + " " + getName() + ". Servings left: " + servingsLeft);
    }

    @Override
    public String toString() {
        return "Main course: " + super.toString() + " (" + servingsLeft + " servings left)";
    }

}

class Dessert extends MenuItem {

    private int scoopsLeft;

    public Dessert(String name, double price, int scoopsLeft) {
        super(name, price);
        this.scoopsLeft = scoopsLeft;
    }

    public int getScoopsLeft() {
        return scoopsLeft;
    }

    public void setScoopsLeft(int scoopsLeft) {
        this.scoopsLeft = scoopsLeft;
    }

    @Override
    public double getTotalPrice(int quantity) {
        return (getPrice() * 1.50) *quantity;
    }    

    @Override
    public void serve(int quantity) {
        scoopsLeft -= quantity;
        System.out.println("Serving " + quantity + " " + getName() + "with ice cream");
    }

    @Override
    public String toString() {
        return "Dessert: " + super.toString() + " (" + scoopsLeft + " ice cream scoops left)";
    }

}

class chef {

    private String name;
    private int ordercompleted;

    public chef(String name, int ordercompleted) {
        this.name = name;
        this.ordercompleted = ordercompleted;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getOrdercompleted() {
        return ordercompleted;
    }

    public void setOrdercompleted(int ordercompleted) {
        this.ordercompleted = ordercompleted;
    }

    public void completeOrder() {
        ordercompleted++;
    }
    

    public boolean hasReachedTarget() {
        return ordercompleted >= 3;
    }

    public String toString() {
        return "Chef Name: " + name + ", Orders Completed: " + ordercompleted+", has reached target: "+hasReachedTarget();
    }
    
}


class In {
    private static Scanner in = new Scanner(System.in);

    public static String nextLine() {
        return in.nextLine();
    }

    public static char nextChar() {
        return in.nextLine().charAt(0);
    }

    public static char nextUpperChar() {
        return in.nextLine().toUpperCase().charAt(0);
    }

    public static int nextInt() {
        int i = in.nextInt();
        in.nextLine();
        return i;
    }

    public static double nextDouble() {
        double d = in.nextDouble();
        in.nextLine();
        return d;
    }
}