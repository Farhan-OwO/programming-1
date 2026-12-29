import java.util.ArrayList;
import java.util.Arrays;

public class Week7Warmup {

    public static void main(String[] args) {
        
        ArrayList <Integer> values = new ArrayList<>();
        
        for(int i =0; i<11;i++){
            values.add(i);
            System.out.print(values.get(i)+", ");
        }

        ArrayList<Integer> moreValues = new ArrayList<>(Arrays.asList(100, 200, 300, 400));
        System.out.println("\n" + moreValues);
        
    }
    
}


class TestCircles {

    public static void main(String[] args) {
        ArrayList<Circle> circs = new ArrayList<>();
        circs.add(new Circle(2.0));
        circs.add(new Circle(4.0));
        circs.add(new Circle(6.0));

        circs.get(1).doubleRadius();

        circs.set(2, new Circle(100));

        for (Circle c : circs) {
            c.doubleRadius();
            System.out.println(c);
        }

        for (int i = 1; i < 20; i++) {
            circs.add(new Circle(i));
        }

        for (int i = circs.size() - 1; i >= 0; i--) {
            if (circs.get(i).radius > 10.0) {
                circs.remove(i);
            }
        }

        System.out.println("\nAfter removal:");
        for (Circle c : circs) {
            System.out.println(c);
        }
    }
}



class Circle {

    double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public void doubleRadius(){
        radius = radius * 2;
    }

    public String toString() {
        return "Circle radius = " + radius;
    }


}

