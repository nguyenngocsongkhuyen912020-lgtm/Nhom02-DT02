# CHECKLIST CẤU TRÚC ĐÓNG GÓI – ĐT02 (A5/1 VÀ RC4)

**Người phụ trách:** Lê Thị Mỹ Châu  
**Ngày cập nhật:** 07/12/2026

> Checklist được lập dựa trên cây thư mục dự án và kết quả kiểm tra mã nguồn thực tế trên nhánh `main` (cập nhật lần 2 ngày 07/12/2026).
>
> Chỉ đánh dấu hoàn thành khi đã kiểm tra trực tiếp. Những nội dung chưa có đủ bằng chứng được ghi là "Chưa xác nhận".

## 1. Cấu trúc thư mục dự án

Các thành phần đã quan sát được tại thư mục gốc:
```
DT02-StreamCipher/
├── evidence/
│   └── 01-unit-test-62-pass.png
├── src/
│   ├── main/java/vn/edu/dt02/
│   │   ├── cipher/
│   │   ├── service/
│   │   └── Main.java
│   └── test/java/vn/edu/dt02/
│       ├── cipher/
│       └── service/
├── tests/
│   └── rc4-test-vectors.md
├── .gitignore
├── pom.xml
├── README.md
├── TEST_CASES.md
├── integration-test-list.md
└── packaging-checklist.md
```
Các file và thư mục trên được ghi nhận từ quá trình kiểm tra dự án ngày 07/12/2026. Cấu trúc sẽ tiếp tục cập nhật khi PR #9 (`feature/trace`) và bản tích hợp `Main.java` được merge vào `main`.

## 2. Checklist các thành phần cần đóng gói

| STT | Thành phần | Tình trạng trên main | Người phụ trách | Ghi chú |
|---|---|---|---|---|
| 1 | `pom.xml` | Đã có | Song Khuyên | Đã cấu hình Java 21 (`maven.compiler.source`/`target` = 21) và JUnit Jupiter 5.10.2. |
| 2 | `README.md` | **Đã cập nhật (07/12/2026)** | Mỹ Châu | Đã bổ sung đầy đủ môi trường Java 21, cấu trúc thư mục, hướng dẫn chạy test và quy ước dữ liệu mẫu. |
| 3 | `TEST_CASES.md` | Đã có | Thùy Trang | Tài liệu test chung của nhóm. |
| 4 | `tests/rc4-test-vectors.md` | Đã có | Song Khuyên | Tài liệu vector kiểm thử RC4; có ghi nguồn Wikipedia và RFC 6229. |
| 5 | `evidence/` | Đã có (đang bổ sung) | Cả nhóm; Châu tổng hợp | Đã có `01-unit-test-62-pass.png`. Cần bổ sung minh chứng chạy A5/1, RC4, ReuseDemo qua `Main.java`. |
| 6 | `RC4.java` | Đã có | Song Khuyên | Nằm trong package `vn.edu.dt02.cipher`. |
| 7 | `RC4Listener.java` | Đã có | Song Khuyên | Giao diện nhận trạng thái trung gian của RC4. |
| 8 | `RC4Demo.java` | Đã có | Song Khuyên | Chương trình demo thuật toán RC4. |
| 9 | `A51.java` | Đã có | Gia Bảo | Nằm trong package `vn.edu.dt02.cipher`. |
| 10 | `A51State.java` | Đã có | Gia Bảo | Thành phần trạng thái của A5/1. |
| 11 | `A51TraceStep.java` | Đã có | Gia Bảo | Thành phần lưu thông tin từng bước xử lý. |
| 12 | `A51Test.java` | Đã có | Thùy Trang | Đã chạy 20/20 test thành công trên `main` ngày 07/12/2026. |
| 13 | `RC4Test.java` | **Đã có (khôi phục)** | Song Khuyên / Thùy Trang | Đã khôi phục 22 test trong `src/test/java/vn/edu/dt02/cipher/RC4Test.java`; xác nhận 62/62 test Pass ngày 07/12/2026 (`LI01` đã giải quyết). |
| 14 | `ReuseDemo.java` | Đã có | Thu An | Đã được tích hợp qua PR #3. |
| 15 | `ReuseDemoTest.java` | Đã có | Thu An | Đã chạy 20/20 test thành công trên `main` ngày 07/12/2026. |
| 16 | `A51Trace.java` | Đã review trên PR #9 | Thúy Hằng | Nằm ở nhánh `feature/trace` (PR #9); đã kiểm tra code và chạy `TraceDemo` thành công ngày 07/12/2026, đang chờ merge vào `main`. |
| 17 | `RC4Trace.java` | Đã review trên PR #9 | Thúy Hằng | Nằm ở nhánh `feature/trace` (PR #9); đã kiểm tra code và chạy `TraceDemo` thành công ngày 07/12/2026, đang chờ merge vào `main`. |
| 18 | `Main.java` | **Chưa hoàn thiện** | Quỳnh Trân | File trên `main` mới chỉ chứa code khung mặc định (`Hello and welcome!`), chưa có menu tích hợp (lỗi `LI02`). |
| 19 | Dữ liệu mẫu | Chưa xác nhận | Cả nhóm | Kiểm tra dữ liệu đầu vào dùng cho demo và kiểm thử tích hợp. |
| 20 | Báo cáo | Chưa xác nhận | Cả nhóm | Kiểm tra phiên bản báo cáo cuối cùng. |
| 21 | Slide thuyết trình | Chưa xác nhận | Cả nhóm | Kiểm tra file trình chiếu. |
| 22 | Video demo (không quá 5 phút) | Chưa xác nhận | Cả nhóm | Kiểm tra video và thời lượng theo yêu cầu. |

## 3. Checklist minh chứng kiểm thử

| STT | Nội dung minh chứng | Tình trạng | Ghi chú |
|---|---|---|---|
| 1 | Ảnh kết quả `mvn test` ban đầu trên `main` | Đã chụp (lưu lịch sử) | Tên file: `evidence/maven_test_main_40_pass.png.png`; thể hiện 40 test ngày 30/11/2026. |
| 2 | Minh chứng A5/1 chạy qua Main | Chưa có | Chờ `Main.java` tích hợp (`LI02`). |
| 3 | Minh chứng RC4 chạy qua Main | Chưa có | Chờ `Main.java` tích hợp và merge PR #9. |
| 4 | Minh chứng vector kiểm thử RC4 | Chưa có | Đối chiếu với `tests/rc4-test-vectors.md` qua `Main.java`. |
| 5 | Minh chứng ReuseDemo chạy qua Main | Chưa có | Chờ `Main.java` tích hợp (`LI02`). |
| 6 | Minh chứng xử lý dữ liệu không hợp lệ | Chưa có | Thực hiện các ca TH05, TH11, TH13 và TH14 qua `Main.java`. |
| 7 | Minh chứng chạy toàn bộ bộ test sau khi xử lý LI01 | **Đã có (07/12/2026)** | File `evidence/01-unit-test-62-pass.png` (xác nhận **62/62 test Pass**, `BUILD SUCCESS`). |

## 4. Kiểm tra an toàn kho mã nguồn

| STT | Nội dung kiểm tra | Tình trạng | Ghi chú |
|---|---|---|---|
| 1 | Có file `.gitignore` | Đã có | Đã quan sát trong thư mục gốc. |
| 2 | Không đưa thư mục `target/` vào Git | Đã kiểm tra trạng thái | Thư mục `target/` được loại trừ khi commit. |
| 3 | Không có khóa thật, mật khẩu hoặc thông tin cá nhân trong mã nguồn | Chưa kiểm tra toàn bộ | Cần rà soát lại toàn bộ repo sau khi tích hợp `Main.java`. |
| 4 | Dữ liệu demo là dữ liệu giả lập | Đã xác nhận phần unit test | Các khóa thử (`12345678`, `Key`, `Wiki`, `Secret`) đều là dữ liệu mẫu công khai. |
| 5 | Vector thử RC4 có nguồn tham khảo rõ ràng | Đã có tài liệu nguồn | Ghi rõ nguồn Wikipedia và RFC 6229 trong `tests/rc4-test-vectors.md`. |

## 5. Kiểm tra cuối cùng bằng bản clone mới

Các bước dưới đây sẽ được thực hiện sau khi nhóm hoàn thiện tích hợp (`Main.java` và PR #9):

- [ ] Clone repo vào một thư mục mới.
- [ ] Kiểm tra cấu trúc thư mục sau khi clone.
- [ ] Đọc và thực hiện đúng các bước trong `README.md`.
- [ ] Kiểm tra môi trường JDK và Maven theo cấu hình `pom.xml`.
- [x] Chạy `mvn test`, ghi lại số lượng test thực tế sau khi xử lý `LI01` (đã xác nhận 62/62 test Pass ngày 07/12/2026).
- [ ] Chạy chương trình thông qua `Main.java`.
- [ ] Kiểm tra các chức năng A5/1, RC4 và ReuseDemo.
- [ ] Kiểm tra các trường hợp nhập dữ liệu không hợp lệ.
- [ ] Lưu ảnh hoặc log minh chứng.
- [ ] Đối chiếu kết quả thực tế với nội dung `README.md`.
- [ ] Hoàn thiện báo cáo và checklist đóng gói.

**Kết luận hiện tại:** Toàn bộ 62/62 unit test đã chạy đạt và tài liệu `README.md` cùng minh chứng `01-unit-test-62-pass.png` đã được cập nhật. Dự án chưa đủ điều kiện xác nhận kiểm thử tích hợp hoàn chỉnh do `Main.java` trên nhánh `main` chưa tích hợp menu (`LI02`) và PR #9 (`feature/trace`) đang chờ hợp nhất.