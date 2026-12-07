public class PetDog {
    private String name;
    private int age;
    private String breed;

    public PetDog() {
        this.name = "Buddy";
        this.age = 1;
        this.breed = "Mixed Breed";
    }

    public PetDog(String name, int age, String breed) {
        this.name = name;
        this.age = (age >= 0) ? age : 0;
        this.breed = breed;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        if (name != null && !name.isEmpty()) {
            this.name = name;
        }
    }

    public int getAge() {
        return this.age;
    }

    public void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        }
    }

    public String getBreed() {
        return this.breed;
    }

    public void setBreed(String breed) {
        if (breed != null && !breed.isEmpty()) {
            this.breed = breed;
        }
    }

    public void bark() {
        System.out.println(this.name + " (" + this.breed + ") says: Woof! Woof!");
    }

    public void doSpin() {
        System.out.println(this.name + " spins around excitedly!");
    }

    public void run() {
        System.out.println(this.name + " (age " + this.age + ") is running fast!");
    }

    public void displayInfo() {
        System.out.println("Name: " + this.name + " | Age: " + this.age + " | Breed: " + this.breed);
    }

    public static void main(String[] args) {
        PetDog dog1 = new PetDog();
        PetDog dog2 = new PetDog("Milo", 3, "Beagle");

        dog1.displayInfo();
        dog1.bark();
        dog1.doSpin();

        System.out.println();

        dog2.displayInfo();
        dog2.run();
        dog2.doSpin();
        dog2.bark();
    }
}