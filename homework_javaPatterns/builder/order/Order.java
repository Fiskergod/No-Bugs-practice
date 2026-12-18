package homework_javaPatterns.builder.order;

import java.util.List;

public class Order {
    private List<Product> products;
    private int discount;
    private String paymentMethod;

    public Order(List<Product> products, int discount, String paymentMethod) {
        this.products = List.copyOf(products);
        this.discount = discount;
        this.paymentMethod = paymentMethod;
    }

    public void showOrder() {
        int totalPrice = 0;

        System.out.println("Товары: ");

        for (Product product : products) {
            System.out.println(product.getName() + " - " + product.getPrice() + "руб");
            totalPrice += product.getPrice();
        }

        totalPrice -= totalPrice * discount / 100;

        System.out.println("Скидка " + "- " + discount + "%");
        System.out.println("Метод оплаты " + " - " + paymentMethod);
        System.out.println("Цена со скидкой " + " = " + totalPrice + "руб.");
    }
}