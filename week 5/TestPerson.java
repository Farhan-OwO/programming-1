class Person{
    String name;
    Person(String n){
        this.name = n;
    }

    void sayHellow(){
        System.out.println("hi my name is "+this.name);
    }
}

public class TestPerson {
    public static void main(String[] args) {
        Person[] p = new Person[100];
        p[10] = new Person("farhan");
        p[20] = new Person("fahim");
        p[30] = new Person("mirza");
        p[40] = new Person("tom");
        p[50] = new Person("chor");
        p[56] = new Person("dakat");

        for (Person pi : p) {
            if (pi != null) {
                pi.sayHellow();
            }
        }
    }
}