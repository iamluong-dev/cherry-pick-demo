package dev.iamluong.shop.controller;

import dev.iamluong.shop.model.Invoice;
import dev.iamluong.shop.service.InvoiceService;
import dev.iamluong.shop.service.OrderService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

/** Endpoint in hoa don: GET /orders/{id}/invoice -> hoa don dang text. */
@RestController
public class InvoiceController {

    private final OrderService orderService;
    private final InvoiceService invoiceService;

    public InvoiceController(OrderService orderService, InvoiceService invoiceService) {
        this.orderService = orderService;
        this.invoiceService = invoiceService;
    }

    @GetMapping(value = "/orders/{id}/invoice", produces = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<String> printInvoice(@PathVariable long id) {
        return orderService.findOrder(id)
                .map(order -> {
                    Invoice invoice = invoiceService.issue(order);
                    return ResponseEntity.ok(invoiceService.renderText(invoice, order));
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
