import java.util.Arrays;
import java.util.Objects;

// Класс товара
class Product {
    private final int id;
    private final String name;
    private final int price;
    private final String category;

    public Product(int id, String name, int price, String category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
    }

    @Override
    public String toString() {
        return String.format("Товар[артикул=%d, название=%s, цена=%d, категория=%s]",
                id, name, price, category);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Product product = (Product) obj;
        return id == product.id &&
                Objects.equals(category, product.category);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, category);
    }

    // Геттеры (если понадобятся)
    public int getId() { return id; }
    public String getName() { return name; }
    public int getPrice() { return price; }
    public String getCategory() { return category; }
}

// Класс заказа
class Order {
    private final String customer;
    private final Product[] basket;

    public Order(String customer, Product[] basket) {
        this.customer = customer;
        this.basket = basket.clone(); // защита от внешних изменений.
    }

    @Override
    public String toString() {
        return "Заказ[клиент=" + customer + ", корзина=" + Arrays.toString(basket) + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Order order = (Order) obj;
        if (!Objects.equals(customer, order.customer)) return false;
        if (basket.length != order.basket.length) return false;
        for (int i = 0; i < basket.length; i++) {
            // Сравниваем элементы, учитывая возможность null.
            if (!Objects.equals(basket[i], order.basket[i])) return false;
        }
        return true;
    }

    @Override
    public int hashCode() {
        return Objects.hash(customer, Arrays.hashCode(basket));
    }
}

// Точка входа
public class Main {
    public static void main(String[] args) {
        // ------------------- ТЕСТИРОВАНИЕ ТОВАРОВ -------------------
        System.out.println("=== Тест товаров ===");
        Product phone = new Product(1, "Смартфон", 50000, "Электроника");
        Product laptop = new Product(2, "Ноутбук", 80000, "Электроника");
        Product samePhone = new Product(1, "Телефон", 45000, "Электроника"); // тот же id и категория.
        Product tablet = new Product(3, "Планшет", 30000, "Электроника");
        Product otherCategory = new Product(1, "Смартфон", 50000, "Бытовая техника");

        System.out.println(phone);
        System.out.println(laptop);
        System.out.println(samePhone);
        System.out.println(tablet);
        System.out.println(otherCategory);

        System.out.println("\nСравнение товаров:");
        System.out.println("phone.equals(samePhone): " + phone.equals(samePhone));     // true.
        System.out.println("phone.equals(laptop): " + phone.equals(laptop));           // false.
        System.out.println("phone.equals(otherCategory): " + phone.equals(otherCategory)); // false.
        System.out.println("phone.equals(null): " + phone.equals(null));               // false.

        // ------------------- ТЕСТИРОВАНИЕ ЗАКАЗОВ. -------------------
        System.out.println("\n=== Тест заказов ===");
        Product[] basket1 = {phone, laptop};
        Product[] basket2 = {phone, laptop};
        Product[] basket3 = {phone, tablet};
        Product[] basket4 = {phone, laptop, tablet};

        Order order1 = new Order("Иван", basket1);
        Order order2 = new Order("Иван", basket2);
        Order order3 = new Order("Петр", basket2);
        Order order4 = new Order("Иван", basket3);
        Order order5 = new Order("Иван", basket4);

        System.out.println(order1);
        System.out.println(order2);
        System.out.println(order3);
        System.out.println(order4);
        System.out.println(order5);

        System.out.println("\nСравнение заказов:");
        System.out.println("order1.equals(order2): " + order1.equals(order2)); // true (одинаковые.)
        System.out.println("order1.equals(order3): " + order1.equals(order3)); // false (разные клиенты.)
        System.out.println("order1.equals(order4): " + order1.equals(order4)); // false (разные корзины.)
        System.out.println("order1.equals(order5): " + order1.equals(order5)); // false (разная длина корзины.)
        System.out.println("order1.equals(null): " + order1.equals(null));     // false
    }
}