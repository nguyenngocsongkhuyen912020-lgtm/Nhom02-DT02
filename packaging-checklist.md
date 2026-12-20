# CHECKLIST CẤU TRÚC ĐÓNG GÓI – ĐT02 (A5/1 VÀ RC4)

**Người phụ trách:** Lê Thị Mỹ Châu  
**Ngày cập nhật:** 20/12/2026

> Checklist được lập dựa trên cây thư mục dự án và kết quả kiểm tra mã nguồn thực tế trên nhánh `main` sau khi hợp nhất PR #11 (`feature/menu-integration`, commit `0a7d758`) ngày 20/12/2026.

## 1. Cấu trúc thư mục dự án

DT02-StreamCipher/
- `evidence/`
    - `01-unit-test-62-pass.png`
    - `Main_Integration/` (12 ảnh minh chứng chạy A5/1, RC4, Trace, ReuseDemo, lỗi nhập liệu và thoát)
- `src/`
    - `main/java/vn/edu/dt02/` (`cipher/`, `service/`, `Main.java`)
    - `test/java/vn/edu/dt02/` (`cipher/`, `service/`)
- `tests/rc4-test-vectors.md`
- `.gitignore`
- `BAO_CAO_KIEM_THU.md`
- `pom.xml`
- `README.md`
- `TEST_CASES.md`
- `integration-test-list.md`
- `packaging-checklist.md`

## 2. Checklist các thành phần cần đóng gói

| STT | Thành phần | Tình trạng trên main | Người phụ trách | Ghi chú |
|---|---|---|---|---|
| 1 | `pom.xml` | Đã có | Song Khuyên | Đã cấu hình Java 21 (`maven.compiler.source`/`target` = 21) và JUnit Jupiter 5.10.2. |
| 2 | `README.md` | **Đã cập nhật (20/12/2026)** | Mỹ Châu / Quỳnh Trân | Đã hợp nhất nội dung môi trường Java 21, cấu trúc thư mục, hướng dẫn chạy test và menu `Main.java`. |
| 3 | `BAO_CAO_KIEM_THU.md` | **Đã có (20/12/2026)** | Quỳnh Trân | Báo cáo kiểm thử chi tiết (666 dòng) được thêm qua PR #11. |
| 4 | `TEST_CASES.md` | Đã có | Thùy Trang | Tài liệu test chung của nhóm. |
| 5 | `tests/rc4-test-vectors.md` | Đã có | Song Khuyên | Tài liệu vector kiểm thử RC4; có ghi nguồn Wikipedia và RFC 6229. |
| 6 | `evidence/` | **Đã đầy đủ** | Cả nhóm; Châu tổng hợp | Gồm `01-unit-test-62-pass.png` và 12 ảnh trong `evidence/Main_Integration/`. |
| 7 | `RC4.java` | Đã có | Song Khuyên | Nằm trong package `vn.edu.dt02.cipher`. |
| 8 | `RC4Listener.java` | Đã có | Song Khuyên | Giao diện nhận trạng thái trung gian của RC4. |
| 9 | `RC4Demo.java` | Đã có | Song Khuyên | Chương trình demo thuật toán RC4. |
| 10 | `A51.java` | Đã có | Gia Bảo | Nằm trong package `vn.edu.dt02.cipher`. |
| 11 | `A51State.java` | Đã có | Gia Bảo | Thành phần trạng thái của A5/1. |
| 12 | `A51TraceStep.java` | Đã có | Gia Bảo | Thành phần lưu thông tin từng bước xử lý. |
| 13 | `A51Test.java` | Đã có | Thùy Trang | Đã chạy 20/20 test Pass ngày 20/12/2026. |
| 14 | `RC4Test.java` | **Đã có (khôi phục)** | Song Khuyên / Thùy Trang | Đã chạy 22/22 test Pass ngày 20/12/2026 (`LI01` đã giải quyết). |
| 15 | `ReuseDemo.java` | Đã có | Thu An | Đã tích hợp qua PR #3. |
| 16 | `ReuseDemoTest.java` | Đã có | Thu An | Đã chạy 20/20 test Pass ngày 20/12/2026. |
| 17 | `A51Trace.java` | **Đã tích hợp** | Thúy Hằng | Đã chạy Trace 128 bước thành công qua `Main.java`. |
| 18 | `RC4Trace.java` | **Đã tích hợp** | Thúy Hằng | Đã chạy Trace KSA/PRGA thành công qua `Main.java`. |
| 19 | `Main.java` | **Đã hoàn thiện (20/12/2026)** | Quỳnh Trân | Đã merge PR #11 (commit `0a7d758`), đầy đủ menu A5/1, RC4, ReuseDemo và thoát (`LI02` đã giải quyết). |
| 20 | Dữ liệu mẫu | Đã xác nhận | Cả nhóm | Dùng dữ liệu mẫu chuẩn (`1234567890ABCDEF`, `Key`, `HELLO WORLD`, `Plaintext`). |
| 21 | Báo cáo cuối kỳ (Google Doc) | Đang hoàn thiện | Cả nhóm | Châu đã hoàn thiện nội dung Mục 6.5 (Kiểm thử tích hợp và minh chứng). |
| 22 | Slide thuyết trình | Chưa xác nhận | Cả nhóm | Kiểm tra file trình chiếu trước khi nộp. |
| 23 | Video demo (không quá 5 phút) | Chưa xác nhận | Cả nhóm | Kiểm tra video và thời lượng theo yêu cầu. |

## 3. Checklist minh chứng kiểm thử

| STT | Nội dung minh chứng | Tình trạng | Ghi chú |
|---|---|---|---|
| 1 | Ảnh kết quả `mvn test` ban đầu trên `main` | Đã chụp (lưu lịch sử) | `evidence/maven_test_main_40_pass.png.png` (40 test ngày 30/11/2026). |
| 2 | Minh chứng A5/1 chạy qua Main | **Đã có** | `Sinh keystream A51.png`, `mã hóa văn bản A51.png`, `giai ma tu HEX A51.png`, `Trace A51.png`. |
| 3 | Minh chứng RC4 chạy qua Main | **Đã có** | `Sinh keystream RC4.png`, `ma hoa van ban RC4.png`, `giai ma tu HEX RC4.png`, `RC4_Trace_KSA_PRGA.png`, `Xem qua trinh tung buoc RC4.png`. |
| 4 | Minh chứng vector kiểm thử RC4 | **Đã có** | Đối chiếu khớp `tests/rc4-test-vectors.md` (khóa UTF-8 `Key`, bản rõ `Plaintext`). |
| 5 | Minh chứng ReuseDemo chạy qua Main | **Đã có** | `evidence/Main_Integration/demo dung lai keystream.png`. |
| 6 | Minh chứng xử lý dữ liệu không hợp lệ & thoát | **Đã có** | `minh chứng ko hợp lệ.png`, `thoát chương trình.png`. |
| 7 | Minh chứng chạy toàn bộ bộ test sau khi xử lý LI01 & LI02 | **Đã có** | `evidence/01-unit-test-62-pass.png` và xác nhận lại **62/62 test Pass** (`BUILD SUCCESS`) ngày 20/12/2026. |

## 4. Kiểm tra an toàn kho mã nguồn

| STT | Nội dung kiểm tra | Tình trạng | Ghi chú |
|---|---|---|---|
| 1 | Có file `.gitignore` | Đã có | Đã quan sát trong thư mục gốc. |
| 2 | Không đưa thư mục `target/` vào Git | Đã kiểm tra trạng thái | Thư mục `target/` được loại trừ khi commit. |
| 3 | Không có khóa thật, mật khẩu hoặc thông tin cá nhân trong mã nguồn | Đã rà soát cơ bản | Không phát hiện khóa thật hay thông tin nhạy cảm trong mã nguồn. |
| 4 | Dữ liệu demo là dữ liệu giả lập | Đã xác nhận | Các khóa thử (`1234567890ABCDEF`, `Key`, `Wiki`, `Secret`) đều là dữ liệu mẫu công khai. |
| 5 | Vector thử RC4 có nguồn tham khảo rõ ràng | Đã có tài liệu nguồn | Ghi rõ nguồn Wikipedia và RFC 6229 trong `tests/rc4-test-vectors.md`. |

## 5. Kiểm tra cuối cùng trước khi nộp

- [x] Kéo mã nguồn mới nhất từ `origin/main` (commit `0a7d758`).
- [x] Kiểm tra cấu trúc thư mục đầy đủ trên `main`.
- [x] Kiểm tra môi trường JDK và Maven theo cấu hình `pom.xml`.
- [x] Chạy `mvn test`, xác nhận **62/62 test Pass** (`BUILD SUCCESS`) ngày 20/12/2026.
- [x] Chạy chương trình thông qua `Main.java`.
- [x] Kiểm tra các chức năng A5/1, RC4, Trace và ReuseDemo.
- [x] Kiểm tra các trường hợp nhập dữ liệu không hợp lệ.
- [x] Tổng hợp ảnh minh chứng trong `evidence/Main_Integration/`.
- [x] Hoàn thiện nội dung Mục 6.5 báo cáo, `integration-test-list.md` và `packaging-checklist.md`.

**Kết luận hiện tại:** Phần mã nguồn, bộ kiểm thử đơn vị (62/62 Pass), kiểm thử tích hợp trên `Main.java` cùng toàn bộ tài liệu `README.md`, `BAO_CAO_KIEM_THU.md`, `integration-test-list.md` và `packaging-checklist.md` đã hoàn tất trên nhánh `main`. Nhóm chỉ cần rà soát lại Google Doc báo cáo, slide thuyết trình và video demo trước khi nộp.