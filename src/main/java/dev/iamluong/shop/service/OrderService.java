package dev.iamluong.shop.service;

import dev.iamluong.shop.model.Order;
import dev.iamluong.shop.model.OrderItem;
import dev.iamluong.shop.model.Product;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Du lieu mau trong bo nho cho ban demo (chua dung database). */
@Service
public class OrderService {

    private final List<Product> products = List.of(
            new Product(1, "Ban phim co", 820_000),
            new Product(2, "Chuot khong day", 430_000),
            new Product(3, "Man hinh 24 inch", 3_200_000),
            new Product(4, "Ghe cong thai hoc", 2_500_000),
            new Product(5, "Den ban LED", 380_000)
    );

    private final Map<Long, Order> orders = Map.of(
            1L, new Order(1, "Nguyen Van A", List.of(
                    new OrderItem("Ban phim co", 1, 850_000),
                    new OrderItem("Chuot khong day", 2, 450_000)
            )),
            2L, new Order(2, "Tran Thi B", List.of(
                    new OrderItem("Man hinh 24 inch", 1, 3_200_000)
            ))
    );

    public List<Product> findAllProducts() {
        return products;
    }

    public int countProducts() {
        return products.size();
    }

    public Optional<Order> findOrder(long id) {
        return Optional.ofNullable(orders.get(id));
    }
}
