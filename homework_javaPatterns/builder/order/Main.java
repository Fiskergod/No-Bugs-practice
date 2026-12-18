package homework_javaPatterns.builder.order;

public class Main {
    static void main(String[] args) {
        Order order = new OrderBuilder()
                .addProduct(new Product("ПК", 1000.0))
                .addProduct(new Product("Клава", 100.0))
                .setDiscount(5)
                .setPaymentMethod("Кредитная карта.")
                .build();

        order.showOrder();
    }
}