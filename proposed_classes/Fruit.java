import java.util.ArrayList;

/**
 * Represents a fruit with its name, average weight, and available color variants.
 * @author Juan Betancur
 */
public class Fruit {

    /**
     * Common name of the fruit.
     */
    public String name;

    /**
     * Average weight of the fruit in grams.
     */
    private float averageWeight;

    /**
     * List of colors that this fruit can present, using java.util.ArrayList.
     */
    public ArrayList<String> colors;

    /**
     * Creates an instance of the Fruit class.
     * @param name          Common name of the fruit.
     * @param averageWeight Average weight of the fruit in grams.
     */
    public Fruit(String name, float averageWeight) {
        this.name          = name;
        this.averageWeight = averageWeight;
        this.colors        = new ArrayList<>();
    }

    /**
     * Adds a color to the fruit's list of color variants.
     * @param name Color name to add.
     */
    public void setColor(String name) {
        this.colors.add(name);
    }

    /**
     * Returns the list of colors available for this fruit.
     * @return ArrayList containing all registered color names.
     */
    public ArrayList<String> getColors() {
        return colors;
    }

    /**
     * Returns the average weight of the fruit.
     * @return Average weight in grams.
     */
    public float getAverageWeight() {
        return averageWeight;
    }

    /**
     * Sets the average weight of the fruit.
     * @param averageWeight New average weight in grams.
     */
    public void setAverageWeight(float averageWeight) {
        this.averageWeight = averageWeight;
    }

    /**
     * Returns the name of the fruit.
     * @return Fruit name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the fruit.
     * @param name New fruit name.
     */
    public void setName(String name) {
        this.name = name;
    }
}