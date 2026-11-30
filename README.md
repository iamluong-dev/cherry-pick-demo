# Demo bán hàng — Phiên bản B (khuyến mãi mùa đông)

Web bán hàng đơn giản viết bằng Java Spring Boot, dùng làm ví dụ thực hành
`git cherry-pick`: tính năng in hoá đơn được làm trên nhánh
`feature/invoice-printing`, sau đó chỉ chọn đúng các commit hoá đơn
để đưa sang `main`.

## Chạy thử

```bash
mvn spring-boot:run
```

## API hiện có

- `GET /products` — danh sách sản phẩm
- `GET /orders/{id}` — chi tiết đơn hàng (ví dụ: `/orders/1`)

## Ghi chú từ nhánh A

Nhánh A thêm phần này ở cuối file — vùng này merge tự động, không conflict.
