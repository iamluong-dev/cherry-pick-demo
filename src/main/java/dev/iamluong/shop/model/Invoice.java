package dev.iamluong.shop.model;

import java.time.LocalDateTime;

/** Hoa don duoc phat hanh cho mot don hang. */
public record Invoice(String number, long orderId, String customerName,
                      long subtotal, long vat, long grandTotal,
                      LocalDateTime issuedAt) {
}
