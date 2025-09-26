public class ShoppingCartDemo {
    public static void main(String[] args) {
        Product p1 = new Product("Laptop", 800.00, 1);
        Product p2 = new Product("Mouse", 25.50, 2);

        p1.displayProduct();
        p2.displayProduct();
    }
}
