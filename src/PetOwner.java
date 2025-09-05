/**
 * PetOwner class represents a person who can own and care for pets.
 * Complete the TODOs below to create a working PetOwner class.
 */
public class PetOwner {
    String firstName;
    String lastName;


    /**
     * Constructor creates a new pet owner
     *
     * @param firstName owner's first name
     * @param lastName  owner's last name
     */
    public PetOwner(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    /**
     * Returns the owner's full name
     *
     * @return first name + " " + last name
     */
    public String getFullName() {
        return firstName + " " + lastName;
        // HINT: return firstName + " " + lastName;

    }

    /**
     * Adopts a pet by setting this person as the pet's owner
     *
     * @param pet the pet to adopt
     */
    public void adoptPet(Pet pet) {
        pet.setOwner(this);
        System.out.println(getFullName() + " adopted " + pet.name);
    }

    /**
     * Feeds a pet, but only if this person owns it
     *
     * @param pet the pet to feed
     */
    public void feedPet(Pet pet) {
        if (pet.owner == this) {
            pet.feed();
        } else {
            System.out.println(getFullName() + " cannot feed " + pet.name + " - not their pet!");
        }
    }
}
