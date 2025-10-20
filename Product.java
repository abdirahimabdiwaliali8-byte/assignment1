public class Product {
    private String id;
    private String name;
    private double price;
    private double discount;

    public static final double VAT_RATE = 0.05;

    // Constructor
    public Product(String id, String name, double price, double discount) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.discount = discount;
    }

    // Getters
    public String getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public double getDiscount() { return discount; }

    // Calculate price after applying discount
    public double priceAfterDiscount() {
        return price * (1 - discount / 100.0);
    }

    // Calculate final price after discount and adding VAT
    public double finalPrice() {
        double afterDiscount = priceAfterDiscount();
        return afterDiscount * (1 + VAT_RATE);
    }
}
