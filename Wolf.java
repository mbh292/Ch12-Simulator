import java.util.List;
import java.util.Iterator;

/**
 * A simple model of a wolf, implemented as a new apex predator subclass of Animal. 
 * Wolves age, move, hunt foxes, breed, and die.
 *
 * Assumptions:
 * Wolves are at the top of a three tier food chain, rabbits, foxes, wolves.
 * Wolves only eat live foxes in adjacent cells and ignore rabbits.
 * Ignoring rabbits stops wolves from competing with foxes.
 * Foxes and rabbits do not hunt wolves.
 * Wolves only die of old age, starvation, or overcrowding.
 * Each step lowers a wolf's food by 1.
 * Eating a live fox resets food to 28.
 * A wolf eats at most one fox per step.
 * Each wolf occupies one Location on the field.
 * If a wolf eats a fox, it moves into that fox's cell.
 * Otherwise, it moves to a random free adjacent cell.
 * If no prey or free cell is available, the wolf dies of overcrowding.
 * Compared to foxes, wolves mature slower, live longer, breed less often, and have smaller litters.
 * Newborn wolves start at age 0 with full food and are placed in free adjacent cells.
 *
 * @author Mustafa Has
 * @version 2026.12
 */
public class Wolf extends Animal
{

    private static final int BREEDING_AGE = 20;
    private static final int MAX_AGE = 180;
    private static final double BREEDING_PROBABILITY = 0.08;
    private static final int MAX_LITTER_SIZE = 2;
    private static final int FOX_FOOD_VALUE = 28;
    private int foodLevel;
    /**
     * Create a wolf. A wolf can be created as a new born
     * or with a random age and food level.
     *
     * @param randomAge If true, the wolf will have random age and hunger level.
     * @param field The field currently occupied.
     * @param location The location within the field.
     */
    public Wolf(boolean randomAge, Field field, Location location)
    {
        super(field, location);
        if(randomAge) {
            setAge(getRandom().nextInt(MAX_AGE));
            foodLevel = getRandom().nextInt(FOX_FOOD_VALUE);
        }
        else {
            foodLevel = FOX_FOOD_VALUE;
        }
    }

    /**
     * This is what the wolf does most of the time: it hunts for
     * foxes. In the process, it might breed, die of hunger,
     * or die of old age.
     * @param newWolves A list to return newly born wolves.
     */
    @Override
    public void act(List<Animal> newWolves)
    {
        incrementAge();
        incrementHunger();
        if(isAlive()) {
            giveBirth(newWolves);
            Location newLocation = findFood();
            if(newLocation == null) {
                newLocation = getField().freeAdjacentLocation(getLocation());
            }
            if(newLocation != null) {
                setLocation(newLocation);
            }
            else {
                setDead();
            }
        }
    }

    /**
     * Make this wolf more hungry. This could result in the wolf's death.
     */
    private void incrementHunger()
    {
        foodLevel--;
        if(foodLevel <= 0) {
            setDead();
        }
    }

    /**
     * Look for foxes adjacent to the current location.
     * Only the first live fox is eaten.
     * @return Where food was found.
     */
    private Location findFood()
    {
        Field field = getField();
        List<Location> adjacent = field.adjacentLocations(getLocation());
        Iterator<Location> it = adjacent.iterator();
        while(it.hasNext()) {
            Location where = it.next();
            Object animal = field.getObjectAt(where);
            if(animal instanceof Fox) {
                Fox fox = (Fox) animal;
                if(fox.isAlive()) {
                    fox.setDead();
                    foodLevel = FOX_FOOD_VALUE;
                    return where;
                }
            }
        }
        return null;
    }

    /**
     * Check whether or not this wolf is to give birth at this step.
     * New births will be made into free adjacent locations.
     * @param newWolves A list to return newly born wolves.
     */
    private void giveBirth(List<Animal> newWolves)
    {
        Field field = getField();
        List<Location> free = field.getFreeAdjacentLocations(getLocation());
        int births = breed();
        for(int b = 0; b < births && free.size() > 0; b++) {
            Location loc = free.remove(0);
            Wolf young = new Wolf(false, field, loc);
            newWolves.add(young);
        }
    }

    /**
     * Return the breeding age of a wolf.
     * @return The breeding age of a wolf.
     */
    @Override
    protected int getBreedingAge()
    {
        return BREEDING_AGE;
    }

    /**
     * Return the maximum age of a wolf.
     * @return The maximum age of a wolf.
     */
    @Override
    protected int getMaxAge()
    {
        return MAX_AGE;
    }

    /**
     * Return the breeding probability of a wolf.
     * @return The breeding probability of a wolf.
     */
    @Override
    protected double getBreedingProbability()
    {
        return BREEDING_PROBABILITY;
    }

    /**
     * Return the maximum litter size of a wolf.
     * @return The maximum litter size of a wolf.
     */
    @Override
    protected int getMaxLitterSize()
    {
        return MAX_LITTER_SIZE;
    }
}