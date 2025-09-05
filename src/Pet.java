/**
 * Pet class represents a simple pet animal.
 * Complete the TODOs below to create a working Pet class.
 */
public class Pet {

    String name;
    String type;
    boolean isHappy;
    PetOwner owner;


    /**
     * Constructor creates a new pet
     * @param name the pet's name
     * @param type what kind of animal (dog, cat, bird, etc.)
     */
    public Pet(String name, String type) {
        this.name = name;
        this.type = type;
        isHappy = true;
        this.owner = null;
    }

    /**
     * Feeds the pet, making them happy
     */
    public void feed() {
        isHappy = true;

        System.out.println(name + " has been fed!");
    }

    /**
     * Sets who owns this pet
     * @param newOwner the person who will own this pet
     */
    public void setOwner(PetOwner newOwner) {
        this.owner = newOwner;
        System.out.println(name + " now belongs to " + newOwner.getFullName());

    }

    /**
     * Displays all information about this pet
     */
    public void displayInfo() {
        System.out.print("Name: " + name + ", Type: " + type + ", Happy: " + isHappy + ", Owner: ");
        if (owner == null) {
            System.out.println("None");
        } else {
            System.out.println(owner.getFullName());
        }
    }
}
