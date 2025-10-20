public class Product {
    private String id;
    private String name;
    private double price;
    private double discount;

    public Product(String id, String name, double price, double discount) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.discount = discount;
    }

    public double priceAfterDiscount() {
        return price - (price * discount / 100);
    }

    public double finalPrice() {
        double discounted = priceAfterDiscount();
        return discounted + (discounted * 0.05);
    }

    // Display products
    public void display() {
        System.out.println(name + ":");
        System.out.println("Original price → Price after discount → Final price with VAT");
        System.out.printf("%.2f → %.2f → %.2f%n", price, priceAfterDiscount(), finalPrice());
        System.out.println();
    }
}
