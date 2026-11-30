package dev.iamluong.shop.service;

import dev.iamluong.shop.model.Invoice;
import dev.iamluong.shop.model.Order;
import dev.iamluong.shop.model.OrderItem;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Tinh nang in hoa don: phat hanh hoa don cho don hang
 * va dung noi dung hoa don dang text de in ra may in / tra ve API.
 */
@Service
public class InvoiceService {

    private static final double VAT_RATE = 0.10; // VAT 10%

    public Invoice issue(Order order) {
        long subtotal = order.total();
        long vat = Math.round(subtotal * VAT_RATE);
        return new Invoice(
                "HD-%04d".formatted(order.id()),
                order.id(),
                order.customerName(),
                subtotal,
                vat,
                subtotal + vat,
                LocalDateTime.now()
        );
    }

    /** Dung hoa don thanh van ban de in. */
    public String renderText(Invoice invoice, Order order) {
        StringBuilder sb = new StringBuilder();
        sb.append("========== HOA DON BAN HANG ==========\n");
        sb.append("So hoa don : ").append(invoice.number()).append('\n');
        sb.append("Ngay lap   : ")
          .append(invoice.issuedAt().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")))
          .append('\n');
        sb.append("Khach hang : ").append(invoice.customerName()).append('\n');
        sb.append("--------------------------------------\n");
        for (OrderItem item : order.items()) {
            sb.append(String.format("%-20s x%-3d %12s%n",
                    item.productName(), item.quantity(), formatMoney(item.lineTotal())));
        }
        sb.append("--------------------------------------\n");
        sb.append(String.format("Tam tinh   : %15s%n", formatMoney(invoice.subtotal())));
        sb.append(String.format("VAT (10%%)  : %15s%n", formatMoney(invoice.vat())));
        sb.append(String.format("TONG CONG  : %15s%n", formatMoney(invoice.grandTotal())));
        sb.append("======================================\n");
        return sb.toString();
    }

    private String formatMoney(long amount) {
        return "%,d VND".formatted(amount);
    }
}
