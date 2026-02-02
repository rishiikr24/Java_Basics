import java.util.Scanner;

// Base class: Pet
class Pet {
    private int petId;
    private String name;
    private int age;
    private String breed;

    public Pet(int petId, String name, int age, String breed) {
        this.petId = petId;
        this.name = name;
        this.age = age;
        this.breed = breed;
    }

    // Getters (Encapsulation)
    public int getPetId() {
        return petId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getBreed() {
        return breed;
    }

    public void displayPetInfo() {
        System.out.println("Pet ID: " + petId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age + " years");
        System.out.println("Breed: " + breed);
    }
}

// Subclass: Dog (Inheritance)
class Dog extends Pet {
    private boolean trained;

    public Dog(int petId, String name, int age, String breed, boolean trained) {
        super(petId, name, age, breed);
        this.trained = trained;
    }

    @Override
    public void displayPetInfo() {
        super.displayPetInfo();
        System.out.println("Trained: " + (trained ? "Yes" : "No"));
        System.out.println("-----------------------------");
    }
}

// Subclass: Cat (Inheritance)
class Cat extends Pet {
    private boolean indoor;

    public Cat(int petId, String name, int age, String breed, boolean indoor) {
        super(petId, name, age, breed);
        this.indoor = indoor;
    }

    @Override
    public void displayPetInfo() {
        super.displayPetInfo();
        System.out.println("Indoor: " + (indoor ? "Yes" : "No"));
        System.out.println("-----------------------------");
    }
}

// Class: Adoption (Association)
class Adoption {
    private String adopterName;
    private Pet adoptedPet;

    public Adoption(String adopterName, Pet adoptedPet) {
        this.adopterName = adopterName;
        this.adoptedPet = adoptedPet;
    }

    public void confirmAdoption() {
        System.out.println("\n🎉 Adoption Confirmed! 🎉");
        System.out.println("Adopter Name: " + adopterName);
        System.out.println("Adopted Pet Details:");
        adoptedPet.displayPetInfo();
    }
}

// Main class
public class PetAdoptionApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("🐾 Welcome to the Pet Adoption System 🐾\n");

        System.out.print("Enter Pet Type (Dog/Cat): ");
        String type = sc.nextLine();

        System.out.print("Enter Pet ID: ");
        int petId = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.print("Enter Pet Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Pet Age (in years): ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Pet Breed: ");
        String breed = sc.nextLine();

        Pet pet;

        if (type.equalsIgnoreCase("Dog")) {
            System.out.print("Is the dog trained? (yes/no): ");
            boolean trained = sc.nextLine().equalsIgnoreCase("yes");
            pet = new Dog(petId, name, age, breed, trained);
        } else {
            System.out.print("Is the cat an indoor cat? (yes/no): ");
            boolean indoor = sc.nextLine().equalsIgnoreCase("yes");
            pet = new Cat(petId, name, age, breed, indoor);
        }

        System.out.println("\nPet Details:");
        pet.displayPetInfo();

        System.out.print("Enter Adopter Name: ");
        String adopterName = sc.nextLine();

        Adoption adoption = new Adoption(adopterName, pet);
        adoption.confirmAdoption();

        sc.close();
        System.out.println("\nThank you for using the Pet Adoption System 🐕🐈");
    }
}
