import java.util.Objects;

/**
 * Represents a furniture item with specific physical and commercial properties.
 */
public class Furniture {

    private String name;
    private String manufacturer;
    private double price;
    private double height;
    private boolean inStock;

    /**
     * Constructs a Furniture instance with all properties.
     *
     * @param name the name of the furniture
     * @param manufacturer the manufacturer name
     * @param price the price of the item
     * @param height the height of the item
     * @param inStock the availability status
     */
    public Furniture(String name, String manufacturer, double price, double height, boolean inStock) {
        this.name = name;
        this.manufacturer = manufacturer;
        this.price = price;
        this.height = height;
        this.inStock = inStock;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public boolean isInStock() {
        return inStock;
    }

    public void setInStock(boolean inStock) {
        this.inStock = inStock;
    }

    /**
     * Two Furniture objects are considered equal when all fields match.
     *
     * @param o other object
     * @return true when equal
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Furniture furniture = (Furniture) o;
        return Double.compare(furniture.price, price) == 0
                && Double.compare(furniture.height, height) == 0
                && inStock == furniture.inStock
                && Objects.equals(name, furniture.name)
                && Objects.equals(manufacturer, furniture.manufacturer);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, manufacturer, price, height, inStock);
    }

    @Override
    public String toString() {
        return "Furniture{"
                + "name='" + name + '\''
                + ", manufacturer='" + manufacturer + '\''
                + ", price=" + price
                + ", height=" + height
                + ", inStock=" + inStock
                + '}';
    }
}