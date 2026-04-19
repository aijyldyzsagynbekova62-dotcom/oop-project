import java.time.LocalDate;

public class Ingredient {
    private String name;
    private double quantity;
    private LocalDate expiryDate;

    public Ingredient(String name, double quantity, LocalDate expiryDate) {
        this.name = name;
        this.quantity = quantity;
        this.expiryDate = expiryDate;
    }

    public String getName() {
        return name;
    }

    public double getQuantity() {
        return quantity;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    public boolean isExpired() {
        return expiryDate.isBefore(LocalDate.now());
    }

    @Override
    public String toString() {
        return "Name: " + name +
                ", Quantity: " + quantity +
                ", Expiry Date: " + expiryDate +
                (isExpired() ? " [EXPIRED]" : "");
    }
}