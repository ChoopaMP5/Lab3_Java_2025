import java.util.Arrays;
import java.util.Comparator;
import java.util.Optional;

/**
 * Main application class to demonstrate creating, sorting, and searching
 * an array of Furniture objects.
 */
public class Main {

    /**
     * The main entry point of the application.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        Furniture[] inventory = {
                new Furniture("Chair A", "IKEA", 5.0, 2.0, true),
                new Furniture("Chair B", "Jysk", 5.0, 3.0, true),
                new Furniture("Table", "IKEA", 15.0, 4.0, false),
                new Furniture("Stool", "Local", 3.0, 1.0, true),
                new Furniture("Chair C", "Local", 5.0, 3.5, true),
                new Furniture("Sofa", "DivanCo", 15.0, 1.2, true)
        };

        System.out.println("Initial Array:");
        printArray(inventory);

        Comparator<Furniture> furnitureComparator = Comparator
                .comparingDouble(Furniture::getPrice)
                .thenComparing(Comparator.comparingDouble(Furniture::getHeight).reversed());

        Arrays.sort(inventory, furnitureComparator);

        System.out.println("\nSorted Array (Price: Increase, Height: Decrease):");
        printArray(inventory);

        Furniture target = new Furniture("Chair B", "Jysk", 5.0, 3.0, true);
        System.out.println("\nSearching for object: " + target.toString());

        Optional<Furniture> found = Arrays.stream(inventory)
                .filter(item -> item.equals(target)) 
                .findFirst();

        if (found.isPresent()) {
            System.out.println("Object found:");
            System.out.println(found.get());
        } else {
            System.out.println("No identical object found.");
        }
    }

    /**
     * Helper method to print the array to the console.
     *
     * @param array the array of Furniture objects to print
     */
    private static void printArray(Furniture[] array) {
        for (Furniture item : array) {
            System.out.println(item);
        }
    }
}