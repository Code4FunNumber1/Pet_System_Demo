/**
 * PetDemo demonstrates the Pet and PetOwner classes working together.
 * Complete the TODOs below to create a working demonstration.
 */
public class PetDemo {
    public static void main(String[] args) {
        System.out.println("=== Simple Pet System ===\n");

        Pet buddy = new Pet("Buddy", "dog");
        Pet fluffy = new Pet("Fluffy", "cat");

        PetOwner alice = new PetOwner("Alice", "Smith");
        PetOwner bob = new PetOwner("Bob", "Jones");

        // Show initial status
        System.out.println("=== Initial Pet Status ===");
        buddy.displayInfo();
        fluffy.displayInfo();

        System.out.println();

        // Demonstrate adoptions
        System.out.println("=== Adoptions ===");
        alice.adoptPet(buddy);
        bob.adoptPet(fluffy);

        System.out.println();

        // Show updated status
        System.out.println("=== Updated Pet Status ===");
        buddy.displayInfo();
        fluffy.displayInfo();

        System.out.println();

        // Demonstrate feeding with ownership validation
        System.out.println("=== Feeding Time ===");
        alice.feedPet(buddy);
        alice.feedPet(fluffy);
        bob.feedPet(fluffy);

        System.out.println("\n=== Demo Complete ===");
    }
}
