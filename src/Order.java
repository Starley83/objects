import java.util.Arrays;
import java.util.Objects;

public class Order {
    private String customer;
    Product [] basket;

    public Order(String customer,  Product[] basket) {
        this.customer = customer;
        this.basket =   basket;
    }

    @Override
    public String toString() {
        return "Заказ [" +
                "Покупатель " + customer + '\'' +
                ", товары: " + Arrays.toString(basket) +
                "]";
    }

    @Override
    public boolean equals(Object o) {
        if (this==o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Order order = (Order) o;
        return Objects.equals(customer, order.customer) && Objects.deepEquals(basket, order.basket);
    }

    @Override
    public int hashCode() {
        return Objects.hash(customer, Arrays.hashCode(basket));
    }

    public String getCustomer() {
        return customer;
    }

    public Product[] getBasket() {
        return basket;
    }

    public void setBasket(Product[] basket) {
        this.basket = basket;
    }
}
