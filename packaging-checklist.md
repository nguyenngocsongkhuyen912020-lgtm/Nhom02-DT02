
# Checklist cấu trúc đóng gói – ĐT02

Người phụ trách: Lê Thị Mỹ Châu.

> **Trạng thái:** chưa kiểm tra trên repo. Cột "Theo tin nhắn nhóm" chỉ là thông tin nhóm đã báo, **phải xác nhận lại trên repo** rồi mới đổi cột "Tình trạng".

| Mục | Theo tin nhắn nhóm | Tình trạng (xác nhận trên repo) | Người phụ trách | Ghi chú |
|---|---|---|---|---|
| `pom.xml` (JUnit 5) | Có | Chưa xác nhận | Song Khuyên | Chờ nhóm chốt JDK 24 hay 21 |
| `cipher/RC4.java`, `RC4Listener.java`, `RC4Demo.java` | Có | Chưa xác nhận | Song Khuyên | |
| `cipher/A51.java`, `A51State.java`, `A51TraceStep.java` | Có | Chưa xác nhận | Gia Bảo | Package `vn.edu.dt02.cipher` |
| `RC4Test.java`, `A51Test.java` | Có | Chưa xác nhận | Thùy Trang | |
| `tests/rc4-test-vectors.md` (có ghi nguồn) | Có | Chưa xác nhận | Song Khuyên | |
| `ReuseDemo.java` và test | PR #3 chưa merge | Chưa xác nhận | Thu An | |
| `A51Trace.java`, `RC4Trace.java` | Chưa thấy | Chưa xác nhận | Thúy Hằng | |
| `Main.java` (menu) | Chưa thấy | Chưa xác nhận | Quỳnh Trân | |
| `evidence/` (ảnh/log, tên file rõ ràng) | Có ảnh RC4 | Chưa xác nhận | Cả nhóm; Châu tổng hợp | Cần thêm: A5/1, RC4 qua Main, vector RC4, ReuseDemo |
| `TEST_CASES.md` (bảng test đơn vị) | Có | Chưa xác nhận | Thùy Trang | |
| Data mẫu | Chưa rõ | Chưa xác nhận | | |
| `README.md` | Chưa có bản hoàn chỉnh | Chưa xác nhận | Mỹ Châu | Cập nhật trực tiếp README.md ở giai đoạn C |
| Báo cáo | | Chưa xác nhận | Cả nhóm | |
| Slide | | Chưa xác nhận | Cả nhóm | |
| Video demo (≤ 5 phút) | | Chưa xác nhận | Cả nhóm | |

## Kiểm tra an toàn kho mã

- [ ] Không có thư mục `target/` trong repo; `.gitignore` đã loại trừ
- [ ] Không có khóa thật, mật khẩu, dữ liệu cá nhân
- [ ] Mọi dữ liệu demo là dữ liệu giả lập
- [ ] Nguồn vector thử RC4 ghi rõ và kiểm chứng được

## Kiểm tra cuối (clone mới)

- [ ] Clone repo vào thư mục mới
- [ ] Làm đúng từng bước README
- [ ] `mvn test` chạy được, ghi số test thực tế: `<điền>`
- [ ] Chạy `Main`, thử từng mục menu
- [ ] Ghi các sai lệch giữa README và thực tế
