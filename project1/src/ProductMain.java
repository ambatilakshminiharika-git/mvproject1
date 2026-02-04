public class ProductMain {
    public static void main(String[] args) {
        Product prod1 = new Product(1, "Hoodie", 3456.67f);
        Product prod2 = new Product(1, "Hoodie", 3456.67f);

        System.out.println(prod1);
        System.out.println(prod1.equals(prod2));

    }
}