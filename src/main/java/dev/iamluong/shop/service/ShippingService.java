package dev.iamluong.shop.service;

import org.springframework.stereotype.Service;

/** Tinh phi giao hang theo tong don. */
@Service
public class ShippingService {

    public long shippingFee(long total) {
        return total >= 2_000_000 ? 0 : 25_000;
    }
}
