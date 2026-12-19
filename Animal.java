import java.util.List;
import java.util.Random;

/**
 * A class representing shared characteristics of animals.
 * Centralized shared states and behavior
 * @author David J. Barnes and Michael Kölling
 * @version 2016.02.29 (2)
 */
public abstract class Animal
{
    // Random number generator to control breeding and initial state.
    private static final Random rand = Randomizer.getRandom();
    // Whether the animal is alive or not.
    private boolean alive;
    // The animal's field.
    private Field field;
    // The animal's position in the field.
    private Location location;
    // The animal's age.
    private int age;

    /**
     * Create a new animal at location in field.
     * 
     * @param field The field currently occupied.
     * @param location The location within the field.
     */
    public Animal(Field field, Location location)
    {
        alive = true;
        age = 0;
        this.field = field;
        setLocation(location);
    }

    /**
     * Make this animal act - that is: make it do
     * whatever it wants/needs to do.
     * @param newAnimals A list to receive newly born animals.
     */
    abstract public void act(List<Animal> newAnimals);

    /**
     * Check whether the animal is alive or not.
     * @return true if the animal is still alive.
     */
    protected boolean isAlive()
    {
        return alive;
    }

    /**
     * Indicate that the animal is no longer alive.
     * It is removed from the field.
     */
    protected void setDead()
    {
        alive = false;
        if(location != null) {
            field.clear(location);
            location = null;
            field = null;
        }
    }

    /**
     * Return the animal's location.
     * @return The animal's location.
     */
    protected Location getLocation()
    {
        return location;
    }

    /**
     * Place the animal at the new location in the given field.
     * @param newLocation The animal's new location.
     */
    protected void setLocation(Location newLocation)
    {
        if(location != null) {
            field.clear(location);
        }
        location = newLocation;
        field.place(this, newLocation);
    }

    /**
     * Return the animal's field.
     * @return The animal's field.
     */
    protected Field getField()
    {
        return field;
    }

    /**
     * Return the animal's current age.
     * @return The animal's age.
     */
    protected int getAge()
    {
        return age;
    }

    /**
     * Set the animal's age.
     * @param age The animal's new age.
     */
    protected void setAge(int age)
    {
        this.age = age;
    }

    /**
     * Increase the animal's age.
     * Results in the animal's death if it exceeds maximum age.
     */
    protected void incrementAge()
    {
        age++;
        if(age > getMaxAge()) {
            setDead();
        }
    }

    /**
     * An animal can breed if it has reached its breeding age.
     * @return true if the animal can breed
     */
    protected boolean canBreed()
    {
        return age >= getBreedingAge();
    }

    /**
     * Generate a number representing the number of births,
     * if this animal can breed.
     * @return The number of births.
     */
    protected int breed()
    {
        int births = 0;
        if(canBreed() && rand.nextDouble() <= getBreedingProbability()) {
            births = rand.nextInt(getMaxLitterSize()) + 1;
        }
        return births;
    }

    /**
     * Return the shared random number generator.
     * @return The shared Random instance.
     */
    protected static Random getRandom()
    {
        return rand;
    }

    /**
     * Return the age at which this animal can start to breed.
     * @return The breeding age of this animal.
     */
    abstract protected int getBreedingAge();

    /**
     * Return the maximum age.
     * @return The maximum age of this animal.
     */
    abstract protected int getMaxAge();

    /**
     * Return the probability of this animal breeding.
     * @return The breeding probability of this animal.
     */
    abstract protected double getBreedingProbability();

    /**
     * Return the maximum number of offspring in a single litter.
     * @return The maximum litter size of this animal.
     */
    abstract protected int getMaxLitterSize();

}
