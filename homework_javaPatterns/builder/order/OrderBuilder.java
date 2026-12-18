package homework_javaPatterns.builder.order;

import java.util.ArrayList;
import java.util.List;

public class OrderBuilder {
    private List<Product> products = new ArrayList<>();
    private int discount = 0;
    private String paymentMethod = "Наличные";

    public OrderBuilder addProduct(Product product) {
        products.add(product);
        return this;
    }

    public OrderBuilder setDiscount(int discount) {
        if (discount < 0 || discount > 100) {
            throw new IllegalArgumentException("Скидка должна быть от 0 до  100.");
        }

        this.discount = discount;
        return this;
    }

    public OrderBuilder setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
        return this;
    }

    public Order build() {
        return new Order(products, discount, paymentMethod);
    }
}