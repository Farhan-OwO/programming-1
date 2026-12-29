public class Week4TutorialA {


    public static void main(String[] args) {
        Person person1 = new Person("farhan bin", "asad", 22, true);
        Person person2 = new Person("fahin", "zihad", 105, false);

        System.out.println(person1.toString());
        System.out.println(person2.toString());
    }
    
}

class Person{
    String firstName;
    String lastName;
    int age;
    boolean isStudent;

    Person(String n1, String n2, int a, boolean std){
        this.firstName = n1;
        this.lastName = n2;
        this.age = a;
        this.isStudent = std;
    }

    boolean isAdult() {
        if (this.age >= 18) {
            return true;
        } else {
            return false;
        }
    }

    public String toString() {
        if (this.age < 100) {
        return this.firstName + " " + this.lastName + ", Age: " + this.age + ", Student: " + this.isStudent + ", Adult: " + this.isAdult();
        }else{
            return this.firstName + " " + this.lastName + ", Age: " + this.age + ", Student: " + this.isStudent + ", shouldn't you be dead by now?";
        }
    }
}

class point{
    double x;
    double y;

    point(double x, double y){
      this.x = x;
      this.y = y;  
    }

    public boolean inUpperHalfPlane(){
        if(this.y>0){
            return true;
        }else{
            return false;
        }
        
    }
}
