# CHECKLIST CẤU TRÚC ĐÓNG GÓI – ĐT02 (A5/1 VÀ RC4)

**Người phụ trách:** Lê Thị Mỹ Châu  
**Ngày cập nhật:** 30/11/2026

> Checklist được lập dựa trên cây thư mục dự án và kết quả kiểm tra mã nguồn trên nhánh `main`.
>
> Chỉ đánh dấu hoàn thành khi đã kiểm tra trực tiếp. Những nội dung chưa có đủ bằng chứng được ghi là "Chưa xác nhận".

## 1. Cấu trúc thư mục dự án

Các thành phần đã quan sát được tại thư mục gốc:

```text
DT02-StreamCipher/
├── evidence/
├── src/
├── tests/
│   └── rc4-test-vectors.md
├── .gitignore
├── pom.xml
├── README.md
├── TEST_CASES.md
├── integration-test-list.md
└── packaging-checklist.md
```

Các file và thư mục trên được ghi nhận từ quá trình kiểm tra dự án. Cấu trúc có thể được cập nhật khi nhóm hoàn thiện phần tích hợp.

## 2. Checklist các thành phần cần đóng gói

| STT | Thành phần | Tình trạng trên main | Người phụ trách | Ghi chú |
|---|---|---|---|---|
| 1 | `pom.xml` | Đã có | Song Khuyên | Có cấu hình JUnit 5. Cần nhóm thống nhất JDK 21 hay 24; log biên dịch hiện ghi target 21. |
| 2 | `README.md` | Đã có, cần cập nhật | Mỹ Châu | Cập nhật môi trường, hướng dẫn cài đặt, cách chạy chương trình, dữ liệu demo và cách chạy test ở giai đoạn C. |
| 3 | `TEST_CASES.md` | Đã có | Thùy Trang | Tài liệu test chung của nhóm. |
| 4 | `tests/rc4-test-vectors.md` | Đã có | Song Khuyên | Tài liệu vector kiểm thử RC4; có ghi nguồn Wikipedia và RFC 6229. |
| 5 | `evidence/` | Đã có | Cả nhóm; Châu tổng hợp | Cần bổ sung minh chứng chạy A5/1, RC4, ReuseDemo thông qua Main và kết quả kiểm thử tích hợp. |
| 6 | `RC4.java` | Đã có | Song Khuyên | Nằm trong package `vn.edu.dt02.cipher`. |
| 7 | `RC4Listener.java` | Đã có | Song Khuyên | Giao diện nhận trạng thái trung gian của RC4. |
| 8 | `RC4Demo.java` | Đã có | Song Khuyên | Chương trình demo thuật toán RC4. |
| 9 | `A51.java` | Đã có | Gia Bảo | Nằm trong package `vn.edu.dt02.cipher`. |
| 10 | `A51State.java` | Đã có | Gia Bảo | Thành phần trạng thái của A5/1. |
| 11 | `A51TraceStep.java` | Đã có | Gia Bảo | Thành phần lưu thông tin từng bước xử lý. |
| 12 | `A51Test.java` | Đã có | Thùy Trang | Đã chạy 20 test thành công trên `main` ngày 30/11/2026. |
| 13 | `RC4Test.java` | **Thiếu trên main** | Song Khuyên / Thùy Trang | File có trên `origin/feature/rc4`, nhưng bị xóa khỏi lịch sử `main` tại commit `8129213`. Theo LI01, chờ nhóm xác nhận hướng xử lý. |
| 14 | `ReuseDemo.java` | Đã có | Thu An | Đã được tích hợp qua PR #3. |
| 15 | `ReuseDemoTest.java` | Đã có | Thu An | Đã chạy 20 test thành công trên `main` ngày 30/11/2026. |
| 16 | `A51Trace.java` | Chưa xác nhận | Thúy Hằng | Cần kiểm tra sau khi nhóm hoàn thiện phần Trace. |
| 17 | `RC4Trace.java` | Chưa xác nhận | Thúy Hằng | Cần kiểm tra sau khi nhóm hoàn thiện phần Trace. |
| 18 | `Main.java` | Chưa xác nhận | Quỳnh Trân | Chưa thực hiện kiểm thử tích hợp qua Main. |
| 19 | Dữ liệu mẫu | Chưa xác nhận | Cả nhóm | Kiểm tra dữ liệu đầu vào dùng cho demo và kiểm thử. |
| 20 | Báo cáo | Chưa xác nhận | Cả nhóm | Kiểm tra phiên bản báo cáo cuối cùng. |
| 21 | Slide thuyết trình | Chưa xác nhận | Cả nhóm | Kiểm tra file trình chiếu. |
| 22 | Video demo (không quá 5 phút) | Chưa xác nhận | Cả nhóm | Kiểm tra video và thời lượng theo yêu cầu. |

## 3. Checklist minh chứng kiểm thử

| STT | Nội dung minh chứng | Tình trạng | Ghi chú |
|---|---|---|---|
| 1 | Ảnh kết quả `mvn test` trên `main` | Đã chụp, cần xác nhận file | Tên file: `evidence/maven_test_main_40_pass.png.png`; thể hiện 40 test của A51Test và ReuseDemoTest. |
| 2 | Minh chứng A5/1 chạy qua Main | Chưa có | Chờ Main tích hợp. |
| 3 | Minh chứng RC4 chạy qua Main | Chưa có | Chờ Main và phần Trace. |
| 4 | Minh chứng vector kiểm thử RC4 | Chưa có | Đối chiếu với `tests/rc4-test-vectors.md`. |
| 5 | Minh chứng ReuseDemo chạy qua Main | Chưa có | Chờ Main tích hợp. |
| 6 | Minh chứng xử lý dữ liệu không hợp lệ | Chưa có | Thực hiện các ca TH05, TH11, TH13 và TH14. |
| 7 | Minh chứng chạy toàn bộ bộ test sau khi xử lý LI01 | Chưa có | Chỉ cập nhật sau khi nhóm thống nhất và chạy lại Maven. |

## 4. Kiểm tra an toàn kho mã nguồn

| STT | Nội dung kiểm tra | Tình trạng | Ghi chú |
|---|---|---|---|
| 1 | Có file `.gitignore` | Đã có | Đã quan sát trong thư mục gốc. |
| 2 | Không đưa thư mục `target/` vào Git | Chưa xác nhận đầy đủ | Cần rà soát trạng thái Git và nội dung `.gitignore`. |
| 3 | Không có khóa thật, mật khẩu hoặc thông tin cá nhân trong mã nguồn | Chưa kiểm tra | Cần rà soát toàn bộ repo trước khi đóng gói. |
| 4 | Dữ liệu demo là dữ liệu giả lập | Chưa xác nhận | Kiểm tra các dữ liệu đầu vào và dữ liệu mẫu. |
| 5 | Vector thử RC4 có nguồn tham khảo rõ ràng | Đã có tài liệu nguồn | Kiểm tra lại giá trị vector trước khi nghiệm thu. |

## 5. Kiểm tra cuối cùng bằng bản clone mới

Các bước dưới đây sẽ được thực hiện sau khi nhóm hoàn thiện tích hợp:

- [ ] Clone repo vào một thư mục mới.
- [ ] Kiểm tra cấu trúc thư mục sau khi clone.
- [ ] Đọc và thực hiện đúng các bước trong README.
- [ ] Kiểm tra môi trường JDK và Maven theo phiên bản nhóm thống nhất.
- [ ] Chạy `mvn test`, ghi lại số lượng test thực tế sau khi xử lý LI01.
- [ ] Chạy chương trình thông qua `Main.java`.
- [ ] Kiểm tra các chức năng A5/1, RC4 và ReuseDemo.
- [ ] Kiểm tra các trường hợp nhập dữ liệu không hợp lệ.
- [ ] Lưu ảnh hoặc log minh chứng.
- [ ] Đối chiếu kết quả thực tế với nội dung README.
- [ ] Hoàn thiện báo cáo và checklist đóng gói.

**Kết luận hiện tại:** Phần chuẩn bị tài liệu kiểm thử và checklist đóng gói đã hoàn thành. Dự án chưa đủ điều kiện xác nhận kiểm thử tích hợp hoàn chỉnh do `Main.java`, các lớp Trace và `RC4Test.java` trên `main` chưa được xác nhận đầy đủ.