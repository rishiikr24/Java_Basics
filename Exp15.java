
class Person {

    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void displayInfo() {
        System.out.println("Person Details:");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

public class Exp15 {
    public static void main(String[] args) {
 
        Person person1 = new Person("John", 25);
        Person person2 = new Person("Alice", 30);

        person1.displayInfo();
        System.out.println();
        person2.displayInfo();
    }
}