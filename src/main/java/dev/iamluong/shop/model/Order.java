package dev.iamluong.shop.model;

import java.util.List;

/** Don hang cua khach. */
public record Order(long id, String customerName, List<OrderItem> items) {

    public long total() {
        return items.stream().mapToLong(OrderItem::lineTotal).sum();
    }
}
