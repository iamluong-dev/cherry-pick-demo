package dev.iamluong.shop.model;

/** Mot dong trong don hang: san pham, so luong, don gia (VND). */
public record OrderItem(String productName, int quantity, long unitPrice) {

    public long lineTotal() {
        return quantity * unitPrice;
    }
}
