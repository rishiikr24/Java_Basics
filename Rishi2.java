public class Rishi2 {
    int id;
    String name;
    int age;

    Rishi2() {
        id = 0;
        name = "Unknown";
        age = 0;
    }

    Rishi2(int i, String n) {
        id = i;
        name = n;
        age = 0;
    }

    Rishi2(int i, String n, int a) {
        id = i;
        name = n;
        age = a;
    }

    void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", Age: " + age);
    }

    public static void main(String[] args) {
        Rishi2 s1 = new Rishi2();
        Rishi2 s2 = new Rishi2(101, "Aarushi");
        Rishi2 s3 = new Rishi2(102, "Riya", 20);
        s1.display();
        s2.display();
        s3.display();
    }
}
