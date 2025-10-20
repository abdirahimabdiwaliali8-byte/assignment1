public class main {
    static void main() {
        // Create two products
        Product laptop = new Product("P001", "Laptop", 500.0, 10.0);
        Product phone  = new Product("P002", "Phone", 300.0, 5.0);

        // Get values for laptop
        double laptopOriginal = laptop.getPrice();
        double laptopAfterDiscount = laptop.priceAfterDiscount();
        double laptopFinal = laptop.finalPrice();

        // Get values for phone
        double phoneOriginal = phone.getPrice();
        double phoneAfterDiscount = phone.priceAfterDiscount();
        double phoneFinal = phone.finalPrice();

        // Print step-by-step results
        System.out.println("Detailed Calculation:\n");

        System.out.println("Laptop original: " + laptopOriginal
                + ", after discount: " + laptopAfterDiscount
                + ", final with VAT: " + laptopFinal);

        System.out.println();

        System.out.println("Phone original: " + phoneOriginal
                + ", after discount: " + phoneAfterDiscount
                + ", final with VAT: " + phoneFinal);
    }
}

