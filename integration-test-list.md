# DANH SÁCH KIỂM THỬ TÍCH HỢP – ĐT02 (A5/1 VÀ RC4)

**Người phụ trách:** Lê Thị Mỹ Châu  
**Nhiệm vụ:** Kiểm thử tích hợp, thu thập minh chứng và đóng gói dự án.

> **Trạng thái:** Đã hoàn thành tích hợp `Main.java` (PR #11, commit `0a7d758`), xác nhận **62/62 unit test Pass** ngày 20/12/2026 và hoàn tất đầy đủ 15 ca kiểm thử tích hợp `TH01`–`TH15` thông qua `Main.java` (đã bổ sung 4 ca `TH07`, `TH08`, `TH11`, `TH14` kèm ảnh chụp console ngày 21/12/2026). Lỗi `LI01` và `LI02` đều đã được giải quyết.

## 1. Nhật ký công việc đã hoàn thành

| STT | Công việc | Trạng thái | Ghi chú |
|---|---|---|---|
| 1 | Lấy mã nguồn, kiểm tra nhánh `main` và chạy `git pull` (30/11/2026) | Hoàn thành | Kết quả: `Already up to date` |
| 2 | Tạo nhánh `docs/integration` (30/11/2026) | Hoàn thành | Nhánh phục vụ tài liệu kiểm thử và đóng gói |
| 3 | Tạo `integration-test-list.md` (30/11/2026) | Hoàn thành | Đã xây dựng khung TH01–TH15 |
| 4 | Tạo `packaging-checklist.md` (30/11/2026) | Hoàn thành | Đã xây dựng checklist đóng gói |
| 5 | Commit, push hai file và tạo PR #5 (30/11/2026) | Hoàn thành | PR #5: `docs/integration` → `main` |
| 6 | Gửi yêu cầu review PR #5 (30/11/2026) | Hoàn thành | Reviewer: `thuytrang24` |
| 7 | Xem xét PR #3 – ReuseDemo của Thu An (30/11/2026) | Hoàn thành | PR #3 đã được merge vào `main` |
| 8 | Chạy `mvn test` trên nhánh `main` (30/11/2026) | Hoàn thành | Có 40 test chạy thành công; xem mục 2 |
| 9 | Chụp ảnh kết quả Maven test (30/11/2026) | Đã chụp | File trong `evidence/`: `maven_test_main_40_pass.png.png` |
| 10 | Phát hiện `RC4Test.java` bị xóa khỏi `main` (30/11/2026) | Hoàn thành | Đã xác định commit xóa; lập lỗi `LI01` và thông báo nhóm |
| 11 | Cập nhật code từ `main` và chạy lại `mvn test` (07/12/2026) | Hoàn thành | `RC4Test.java` đã được khôi phục; 62/62 test Pass (`BUILD SUCCESS`) |
| 12 | Lưu minh chứng 62/62 test Pass và cập nhật `README.md` (07/12/2026) | Hoàn thành | Ảnh lưu tại `evidence/01-unit-test-62-pass.png` |
| 13 | Kiểm tra PR #9 (`feature/trace`) và chạy thử `Main.java` trên `main` (07/12/2026) | Hoàn thành | Đã review PR #9; lập lỗi `LI02` do `Main.java` chưa có menu |
| 14 | Giải quyết xung đột `README.md` và merge PR #11 (`feature/menu-integration`) vào `main` (20/12/2026) | Hoàn thành | Commit merge: `0a7d758`; đóng lỗi `LI02` |
| 15 | Kéo `origin/main` về local, chạy lại `mvn test` và kiểm thử tích hợp trên `Main.java` (20/12/2026) | Hoàn thành | 62/62 unit test Pass; chạy xác nhận menu, A5/1, RC4, Trace và ReuseDemo |
| 16 | Chạy bổ sung và lưu ảnh minh chứng 4 ca `TH07`, `TH08`, `TH11`, `TH14` trên `Main.java` (21/12/2026) | Hoàn thành | Đã lưu đủ 4 ảnh trong `evidence/Main_Integration/` |

### 1.1. Kết quả xem xét PR #3 (ReuseDemo)

Qua xem xét phần mã nguồn và kết quả kiểm thử của ReuseDemo, ghi nhận:

- Các phương thức xử lý chính gồm tạo bản mã, XOR hai bản mã và khôi phục một phần bản rõ được tổ chức trong package `vn.edu.dt02.service`.
- Đã đối chiếu thủ công hai kịch bản HELLO/WORLD và CAT/HOUSE. Các giá trị C1, C2, C1 XOR C2, P1 XOR P2 và phần bản rõ khôi phục phù hợp với log.
- Chương trình giới hạn việc khôi phục trong phạm vi đoạn bản rõ đã biết, ví dụ `WOR??`, `HO???`, và có phần giải thích hạn chế của phương pháp.
- Khi hai bản rõ có độ dài khác nhau, chương trình chỉ so sánh phần có độ dài chung và có thông báo tương ứng.
- Góp ý nhỏ: TC16 và TC17 mới kiểm tra trường hợp không phát sinh lỗi; log của kịch bản khác độ dài có thể bổ sung số byte được so sánh.

**Lưu ý khi tích hợp:** Phương thức `runDemo(String, String, byte[], int)` sử dụng tham số `int` làm `knownLength`. Khi dữ liệu không hợp lệ, phương thức có thể ném `IllegalArgumentException`. Phần `Main` đã xử lý gọi demo theo kịch bản dữ liệu ASCII không dấu mặc định.

## 2. Kết quả chạy `mvn test` trên nhánh main

**Ngày thực hiện ban đầu:** 30/11/2026  
**Nhánh:** `main`  
**Công cụ:** Maven tích hợp trong IntelliJ IDEA, thực hiện tại Lifecycle → test.

| Lớp kiểm thử | Số test chạy | Failures | Errors | Skipped |
|---|---:|---:|---:|---:|
| `A51Test` | 20 | 0 | 0 | 0 |
| `ReuseDemoTest` | 20 | 0 | 0 | 0 |
| `RC4Test` | Không xuất hiện | — | — | — |
| **Tổng số test thực tế** | **40** | **0** | **0** | **0** |

**Kết quả:** `BUILD SUCCESS` (chưa có `RC4Test`). **Minh chứng:** `evidence/maven_test_main_40_pass.png.png`.

### 2.1. Kết quả chạy `mvn test` ngày 07/12/2026 và xác nhận lại ngày 20/12/2026 (sau khi merge PR #11)

| Lớp kiểm thử | Số test chạy | Failures | Errors | Skipped |
|---|---:|---:|---:|---:|
| `A51Test` | 20 | 0 | 0 | 0 |
| `RC4Test` | 22 | 0 | 0 | 0 |
| `ReuseDemoTest` | 20 | 0 | 0 | 0 |
| **Tổng số test thực tế** | **62** | **0** | **0** | **0** |

**Kết quả:** `BUILD SUCCESS` (`Time elapsed: 3.666 s` ngày 20/12/2026). **Minh chứng:** `evidence/01-unit-test-62-pass.png`.

## 3. Danh sách ca kiểm thử tích hợp thông qua Main.java

**Môi trường thực hiện:**

- JDK: JDK 25 chạy mã nguồn cấu hình target Java 21 (`pom.xml`).
- Maven: Maven tích hợp trong IntelliJ IDEA (`Lifecycle → test`).
- Phiên bản mã nguồn (commit): `0a7d758` (`main`, sau khi merge PR #11).
- Ngày chạy: 20/12/2026 (bổ sung `TH07`, `TH08`, `TH11`, `TH14` ngày 21/12/2026).

| Mã | Luồng kiểm thử | Dữ liệu đầu vào | Kết quả mong đợi | Kết quả thực tế | Pass/Fail | Minh chứng |
|---|---|---|---|---|---|---|
| TH01 | Khởi động chương trình và hiển thị menu | Không có | Hiển thị menu gồm A5/1, RC4, demo dùng lại keystream và thoát | Hiển thị đầy đủ 4 mục: `1. Mo phong A5/1`, `2. Mo phong RC4`, `3. Demo dung lai keystream`, `0. Thoat` | Pass | Console local (20/12/2026) |
| TH02 | A5/1 – sinh keystream | Khóa HEX `1234567890ABCDEF`, độ dài 16 byte | Sinh keystream ổn định, đúng độ dài | `Keystream (HEX): 2119b71597229824084061d38ac1f025` | Pass | `evidence/Main_Integration/Sinh keystream A51.png` |
| TH03 | A5/1 – mã hóa và giải mã | Khóa HEX `1234567890ABCDEF`, bản rõ `HELLO WORLD` | Giải mã thu được đúng bản rõ ban đầu | Mã hóa: `695cfb59d802cf6b5a0c25` → Giải mã: `HELLO WORLD` (`48454c4c4f20574f524c44`) | Pass | `evidence/Main_Integration/mã hóa văn bản A51.png`, `giai ma tu HEX A51.png` |
| TH04 | A5/1 – chế độ hiển thị từng bước | Khóa HEX `1234567890ABCDEF`, độ dài 16 byte (128 bit) | Hiển thị R1/R2/R3 trước và sau, majority, thanh ghi được dịch và bit keystream | Hiển thị đủ 128 bước, khớp keystream `2119b71597229824084061d38ac1f025` | Pass | `evidence/Main_Integration/Trace A51.png` |
| TH05 | A5/1 – khóa sai độ dài | Khóa rỗng | Hiển thị thông báo lỗi dễ hiểu, chương trình không bị dừng đột ngột | Báo `Du lieu khong hop le: Khoa A5/1 phai dung 8 byte (16 ky tu HEX).` và quay lại menu | Pass | `evidence/Main_Integration/minh chứng ko hợp lệ.png` |
| TH06 | RC4 – vector kiểm thử Wikipedia | Khóa UTF-8 `Key`, bản rõ `Plaintext`, độ dài 16 byte | Keystream `eb9f7781...`, bản mã hex `bbf316e8d940af0ad3` | Keystream `eb9f7781b734ca72a7194a2867b64295`, bản mã `bbf316e8d940af0ad3` | Pass | `evidence/Main_Integration/Sinh keystream RC4.png`, `ma hoa van ban RC4.png` |
| TH07 | RC4 – vector kiểm thử Wikipedia | Khóa UTF-8 `Wiki`, bản rõ `pedia` | Bản mã hex `1021BF0420` | Bản mã (HEX): `1021bf0420` (khớp vector chuẩn; cũng bao phủ trong `RC4Test` 22/22 Pass) | Pass | `evidence/Main_Integration/TH07_RC4_Wiki.png` |
| TH08 | RC4 – vector kiểm thử Wikipedia | Khóa UTF-8 `Secret`, bản rõ `Attack at dawn` | Bản mã hex `45A01F645FC35B383552544B9BF5` | Bản mã (HEX): `45a01f645fc35b383552544b9bf5` (khớp vector chuẩn; cũng bao phủ trong `RC4Test` 22/22 Pass) | Pass | `evidence/Main_Integration/TH08_RC4_Secret.png` |
| TH09 | RC4 – mã hóa và giải mã | Khóa UTF-8 `Key`, bản rõ `Plaintext` | Giải mã thu được đúng bản rõ ban đầu | Giải mã `bbf316e8d940af0ad3` trả về `Plaintext` (`506c61696e74657874`) | Pass | `evidence/Main_Integration/giai ma tu HEX RC4.png` |
| TH10 | RC4 – chế độ hiển thị từng bước KSA/PRGA | Khóa UTF-8, độ dài 4 byte | Hiển thị giai đoạn KSA/PRGA, i, j, trạng thái S và byte keystream | Hiển thị đầy đủ 256 bước KSA (COMPACT) và 4 bước PRGA | Pass | `evidence/Main_Integration/RC4_Trace_KSA_PRGA.png`, `Xem qua trinh tung buoc RC4.png` |
| TH11 | RC4 – khóa không hợp lệ | Khóa rỗng (hoặc dài hơn 256 byte) | Hiển thị thông báo lỗi, chương trình không bị dừng đột ngột | Nhập khóa rỗng báo `Du lieu khong hop le: Khoa RC4 phai dai tu 1 den 256 byte UTF-8.`, quay lại menu không crash | Pass | `evidence/Main_Integration/TH11_RC4_Invalid_Key.png` |
| TH12 | Demo dùng lại keystream | Kịch bản mặc định (`HELLO`/`WORLD`, keystream `12 34 56 78 9A`) | C1 XOR C2 bằng P1 XOR P2; chỉ khôi phục trong phạm vi đoạn bản rõ đã biết | `Equal: true`, `Recovered P2 prefix: WOR`, `Partial P2: WOR??` | Pass | `evidence/Main_Integration/demo dung lai keystream.png` |
| TH13 | Lựa chọn menu không hợp lệ | Nhập ký tự không phải số hoặc bỏ trống | Có thông báo lỗi và quay lại menu | Báo `Vui long nhap mot so nguyen.` và cho phép nhập lại | Pass | `evidence/Main_Integration/minh chứng ko hợp lệ.png` |
| TH14 | Dữ liệu rỗng | Khóa `Key`, bản rõ rỗng (Enter) | Có xử lý hoặc thông báo phù hợp, chương trình không bị dừng đột ngột | Không crash; trả về bản rõ/bản mã rỗng (chưa chặn validate đầu vào ở `Main.java`) | Pass (ghi nhận) | `evidence/Main_Integration/TH14_Empty_Plaintext.png` |
| TH15 | Thoát chương trình | Chọn chức năng `0` | Chương trình kết thúc bình thường | Có ảnh minh chứng trong repo | Pass | `evidence/Main_Integration/thoát chương trình.png` |

**Lưu ý khi kiểm thử RC4 (TH06–TH09):** Giao diện `Main.java` nhận khóa RC4 dạng **chuỗi UTF-8** (ví dụ nhập `Key`, `Wiki`, `Secret`), không phải chuỗi HEX (`4B6579`). Khi nhập đúng khóa, kết quả khớp hoàn toàn với vector thử chuẩn trong `tests/rc4-test-vectors.md`.

## 4. Danh sách lỗi và vấn đề tích hợp

| Mã lỗi | Mô tả lỗi | Bước tái hiện | Module/người phụ trách | Trạng thái | Xác nhận sau khi sửa |
|---|---|---|---|---|---|
| LI01 | `RC4Test.java` gồm 22 test bị xóa khỏi nhánh `main` tại commit `8129213` ngày 29/11/2026. Khi chạy `mvn test` trên `main` ngày 30/11/2026, chỉ có 40 test của `A51Test` và `ReuseDemoTest` được thực thi. | Chạy `git checkout main`, `git pull`, sau đó chạy `mvn test`. | Song Khuyên, Thùy Trang | **Đã giải quyết** – `RC4Test.java` (22 test) đã được khôi phục lên `main`. | Đã xác nhận ngày 07/12/2026 và 20/12/2026: Maven `test` đạt **62/62 test Pass** (`BUILD SUCCESS`). |
| LI02 | File `src/main/java/vn/edu/dt02/Main.java` trên nhánh `main` ban đầu chỉ là code khung mặc định (`Hello and welcome!`), chưa có menu tích hợp. | Chạy `Main.main()` trên nhánh `main` ngày 07/12/2026. | Quỳnh Trân | **Đã giải quyết** – PR #11 (`feature/menu-integration`) đã được merge vào `main` tại commit `0a7d758`. | Đã xác nhận ngày 20/12/2026: Menu `Main.java` hoạt động ổn định, chạy kiểm thử tích hợp A5/1, RC4, Trace và ReuseDemo đạt kết quả đúng. |

**Kết luận:** Bộ kiểm thử đơn vị (62/62 test) và toàn bộ 15 ca kiểm thử tích hợp `TH01`–`TH15` trên `Main.java` đều đã được thực thi, lưu ảnh minh chứng đầy đủ trong `evidence/Main_Integration/` và khớp kết quả mong đợi (ghi nhận thêm trường hợp bản rõ rỗng ở `TH14` chưa chặn validate ở tầng menu nhưng không crash). Toàn bộ lỗi `LI01` và `LI02` đã được khắc phục hoàn toàn.