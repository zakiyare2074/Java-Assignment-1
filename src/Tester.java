public class Tester {
    public static void main(String[] args) {
        Product p1 = new Product("1", "Samsung Z Fold ", 1300.0, 20.0);
        Product p2 = new Product("2", "Samsung S25 Ultra 512GB", 1000.0, 10.0);

        p1.display();
        p2.display();
    }
}
