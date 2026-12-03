# Cherry-pick Demo Shop — Bản B (chiến dịch mùa đông)

Web bán hàng đơn giản viết bằng Java Spring Boot, dùng làm ví dụ thực hành Git:
cherry-pick, merge và xử lý conflict ở nhiều mức độ.

## Giới thiệu

Shop demo bán thiết bị văn phòng. Dữ liệu mẫu để trong bộ nhớ
(chưa dùng database), chạy lên là có sẵn sản phẩm và đơn hàng mẫu
để gọi thử API.

## Danh sách sản phẩm

| Mã | Sản phẩm | Giá (VND) |
|----|----------|-----------|
| 1 | Bàn phím cơ | 820000 |
| 2 | Chuột không dây | 450000 |
| 3 | Màn hình 24 inch | 2990000 |
| 4 | Tai nghe bluetooth | 650000 |
| 5 | Webcam Full HD | 1150000 |

Giá trên là giá niêm yết, chưa gồm khuyến mãi theo mùa.

## Khuyến mãi hiện tại

Khách hàng mua từ 2 sản phẩm trở lên được giảm 8% tổng đơn dịp tri ân cuối năm.
Ưu đãi mùa đông: miễn phí giao hàng cho đơn từ 500.000 VND trong tháng 12.

## Chính sách giao hàng

- Nội thành: giao trong ngày, phí 25.000 VND.
- Ngoại thành: 2–3 ngày, phí 35.000 VND.
- Đơn từ 2.000.000 VND: miễn phí giao hàng.

## Chạy thử

```bash
mvn spring-boot:run
```

## API hiện có

- `GET /products` — danh sách sản phẩm
- `GET /orders/{id}` — chi tiết đơn hàng (ví dụ: `/orders/1`)
- `GET /orders/{id}/invoice` — in hoá đơn của đơn hàng
- `GET /shipping/{orderId}` — tính phí giao hàng của đơn hàng

## Ghi chú

Tài liệu này là bản gốc dùng chung cho các nhánh demo merge.

## Phụ lục B — Lịch bán hàng mùa đông

- Tháng 12: mở bán đợt Giáng sinh.
- Tháng 1: xả kho đầu năm.

Dong demo bo sung: README nay chi thuoc repo A, khong nam trong pham vi dong bo.

Dong demo merge ca nhanh: README cua nhanh feature, khong vao base.
