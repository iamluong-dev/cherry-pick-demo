package dev.iamluong.shop.service;

import org.springframework.stereotype.Service;

/** Tinh giam gia tich diem cho don hang (tinh nang tren nhanh dai han). */
@Service
public class DiscountService {

    public long discountFor(long total, boolean loyalCustomer) {
        if (!loyalCustomer) {
            return 0;
        }
        return total * 12 / 100;
    }
}
