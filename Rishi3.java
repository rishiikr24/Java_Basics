public class Rishi3 {
    private String name;
    private int age;

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        } else {
            System.out.println("Age must be positive!");
        }
    }

    public int getAge() {
        return age;
    }

    public static void main(String[] args) {
        Rishi3 s1 = new Rishi3();
        s1.setName("Aarushi");
        s1.setAge(20);
        System.out.println("Student Name: " + s1.getName());
        System.out.println("Student Age: " + s1.getAge());
    }
}