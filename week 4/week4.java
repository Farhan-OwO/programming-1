public class week4 {

    public static void main(String[] args) {

        Game gta6 = new Game("GTA VI",80,"M");

        System.out.println("game name is : "+gta6.name);
        System.out.println("game price is : "+gta6.price+"$");
        System.out.println("age rating is : "+gta6.pg);

        //achanging 

        gta6.name = "GTA VI remake";

        gta6.price = 200;

        gta6.pg = "R";

        System.out.println("game name is : "+gta6.name);
        System.out.println("game price is : "+gta6.price+"$");
        System.out.println("age rating is : "+gta6.pg);
        
        
    }
}

/**
 * game
 */
class Game {
    String name;
    double price;
    String pg;

    Game(String n, double p,String pgrt){

        this.name = n;
        this.price =p;
        this.pg = pgrt;
        
    }

    
}