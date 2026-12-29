import java.util.Arrays; 
import java.util.ArrayList; 
    
class Week7 { 
    public static void main(String[] args){ 
        ArrayList<String> sizeChart = new ArrayList<>(Arrays.asList("small", "medium"));  
        sizeChart.add("large");
        sizeChart.add("x-large");


        System.out.println(sizeChart.get(0));

        int finalIndex = sizeChart.size() - 1;

        System.out.println(sizeChart.get(finalIndex));

        sizeChart.set(finalIndex, "x-small");

        for (String size : sizeChart) {
            System.out.print("__"+size+"__");
        }

        System.out.println("\n" + sizeChart);
 
    } 
} 
