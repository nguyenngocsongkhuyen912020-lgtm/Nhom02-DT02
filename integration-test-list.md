# DANH SÁCH KIỂM THỬ TÍCH HỢP – ĐT02 (A5/1 VÀ RC4)

**Người phụ trách:** Lê Thị Mỹ Châu
**Nhiệm vụ:** Kiểm thử tích hợp, thu thập minh chứng và đóng gói dự án.

> **Trạng thái:** Phần A (chuẩn bị và kiểm tra ban đầu) đã hoàn thành. Các ca kiểm thử TH01–TH15 thông qua `Main.java` chưa được thực hiện vì đang chờ bản tích hợp của Quỳnh Trân và hai lớp Trace của Thúy Hằng.
>
> Không tự điền Pass/Fail khi chưa chạy kiểm thử thực tế. Số thứ tự các mục menu sẽ được cập nhật sau khi kiểm tra `Main.java`.

## 1. Nhật ký công việc đã hoàn thành (30/11/2026)

| STT | Công việc | Trạng thái | Ghi chú |
|---|---|---|---|
| 1 | Lấy mã nguồn, kiểm tra nhánh `main` và chạy `git pull` | Hoàn thành | Kết quả: `Already up to date` |
| 2 | Tạo nhánh `docs/integration` | Hoàn thành | Nhánh phục vụ tài liệu kiểm thử và đóng gói |
| 3 | Tạo `integration-test-list.md` | Hoàn thành | Đã xây dựng khung TH01–TH15 |
| 4 | Tạo `packaging-checklist.md` | Hoàn thành | Đã xây dựng checklist đóng gói |
| 5 | Commit, push hai file và tạo PR #5 | Hoàn thành | PR #5: `docs/integration` → `main`; chưa merge |
| 6 | Gửi yêu cầu review PR #5 | Hoàn thành | Reviewer: `thuytrang24`; đang chờ phản hồi |
| 7 | Xem xét PR #3 – ReuseDemo của Thu An | Hoàn thành phần xem xét | PR #3 đã được merge vào `main`; việc đăng nhận xét review cần Châu xác nhận |
| 8 | Chạy `mvn test` trên nhánh `main` | Hoàn thành | Có 40 test chạy thành công; xem mục 2 |
| 9 | Chụp ảnh kết quả Maven test | Đã chụp | File dự kiến trong `evidence/`: `maven_test_main_40_pass.png.png` |
| 10 | Phát hiện `RC4Test.java` bị xóa khỏi `main` | Hoàn thành | Đã xác định commit xóa; lập lỗi LI01 và chuẩn bị thông báo nhóm |

### 1.1. Kết quả xem xét PR #3 (ReuseDemo)

Qua xem xét phần mã nguồn và kết quả kiểm thử của ReuseDemo, ghi nhận:

- Các phương thức xử lý chính gồm tạo bản mã, XOR hai bản mã và khôi phục một phần bản rõ được tổ chức trong package `vn.edu.dt02.service`.
- Đã đối chiếu thủ công hai kịch bản HELLO/WORLD và CAT/HOUSE. Các giá trị C1, C2, C1 XOR C2, P1 XOR P2 và phần bản rõ khôi phục phù hợp với log.
- Chương trình giới hạn việc khôi phục trong phạm vi đoạn bản rõ đã biết, ví dụ `WOR??`, `HO???`, và có phần giải thích hạn chế của phương pháp.
- Khi hai bản rõ có độ dài khác nhau, chương trình chỉ so sánh phần có độ dài chung và có thông báo tương ứng.
- Góp ý nhỏ: TC16 và TC17 mới kiểm tra trường hợp không phát sinh lỗi; log của kịch bản khác độ dài có thể bổ sung số byte được so sánh.

**Lưu ý khi tích hợp:** Phương thức `runDemo(String, String, byte[], int)` sử dụng tham số `int` làm `knownLength`. Khi dữ liệu không hợp lệ, phương thức có thể ném `IllegalArgumentException`. Phần `Main` cần xử lý ngoại lệ này để tránh chương trình bị dừng đột ngột. Khi thực hiện TH12 nên sử dụng dữ liệu ASCII không dấu.

## 2. Kết quả chạy `mvn test` trên nhánh main

**Ngày thực hiện:** 30/11/2026  
**Nhánh:** `main`  
**Trạng thái Git:** Đã chạy `git pull`, kết quả `Already up to date`.  
**Công cụ:** Maven tích hợp trong IntelliJ IDEA, thực hiện tại Lifecycle → test.

| Lớp kiểm thử | Số test chạy | Failures | Errors | Skipped |
|---|---:|---:|---:|---:|
| `A51Test` | 20 | 0 | 0 | 0 |
| `ReuseDemoTest` | 20 | 0 | 0 | 0 |
| `RC4Test` | Không xuất hiện | — | — | — |
| **Tổng số test thực tế** | **40** | **0** | **0** | **0** |

**Kết quả:** `BUILD SUCCESS`.

Nhận xét:

- Hai lớp `A51Test` và `ReuseDemoTest` có tổng cộng 40 test được thực thi thành công.
- `RC4Test` không xuất hiện trong kết quả chạy trên `main`, do file kiểm thử này hiện không còn trong mã nguồn của nhánh.
- Vì chưa thực hiện được kiểm thử RC4 bằng lớp test tương ứng nên chưa thể kết luận toàn bộ bộ kiểm thử của dự án đã đạt.

**Đối chiếu kết quả nhóm đã báo cáo:**

- Thùy Trang từng báo cáo 62 test, gồm A51Test (20), RC4Test (22) và ReuseDemoTest (20).
- Thu An từng báo cáo 48 test, gồm A51Test (6), RC4Test (22) và ReuseDemoTest (20), tại thời điểm A51Test còn 6 test.

Các số liệu trên là kết quả được thành viên báo cáo ở những thời điểm khác nhau, không thay thế kết quả chạy thực tế trên `main` ngày 30/11/2026.

**Minh chứng:** `evidence/maven_test_main_40_pass.png.png`.

## 3. Danh sách ca kiểm thử tích hợp thông qua Main.java

**Môi trường thực hiện:**

- JDK: Chờ nhóm xác nhận phiên bản sử dụng chính thức (log biên dịch hiện có ghi target 21).
- Maven: Chưa xác nhận phiên bản.
- Phiên bản mã nguồn (commit): Cập nhật khi thực hiện kiểm thử.
- Ngày chạy: Cập nhật khi thực hiện kiểm thử.

| Mã | Luồng kiểm thử | Dữ liệu đầu vào | Kết quả mong đợi | Kết quả thực tế | Pass/Fail | Minh chứng |
|---|---|---|---|---|---|---|
| TH01 | Khởi động chương trình và hiển thị menu | Không có | Hiển thị menu gồm A5/1, RC4, demo dùng lại keystream và thoát | Chưa chạy | Chưa xác định | Chưa có |
| TH02 | A5/1 – sinh keystream | Khóa 8 byte `12345678`, độ dài 2 byte | Sinh đúng 2 byte; cùng đầu vào cho kết quả giống nhau | Chưa chạy | Chưa xác định | Chưa có |
| TH03 | A5/1 – mã hóa và giải mã | Khóa `12345678`, bản rõ `Hello A5/1` | Giải mã thu được đúng bản rõ ban đầu | Chưa chạy | Chưa xác định | Chưa có |
| TH04 | A5/1 – chế độ hiển thị từng bước | Như TH02 | Có 16 bước; mỗi bước hiển thị R1/R2/R3 trước và sau, majority, thanh ghi được dịch và bit keystream | Chưa chạy | Chưa xác định | Chưa có |
| TH05 | A5/1 – khóa sai độ dài | Khóa khác 8 byte | Hiển thị thông báo lỗi dễ hiểu, chương trình không bị dừng đột ngột | Chưa chạy | Chưa xác định | Chưa có |
| TH06 | RC4 – vector kiểm thử Wikipedia | Khóa `Key`, bản rõ `Plaintext` | Bản mã hex `BBF316E8D940AF0AD3` | Chưa chạy | Chưa xác định | Chưa có |
| TH07 | RC4 – vector kiểm thử Wikipedia | Khóa `Wiki`, bản rõ `pedia` | Bản mã hex `1021BF0420` | Chưa chạy | Chưa xác định | Chưa có |
| TH08 | RC4 – vector kiểm thử Wikipedia | Khóa `Secret`, bản rõ `Attack at dawn` | Bản mã hex `45A01F645FC35B383552544B9BF5` | Chưa chạy | Chưa xác định | Chưa có |
| TH09 | RC4 – mã hóa và giải mã | Một khóa hợp lệ, một bản rõ bất kỳ | Giải mã thu được đúng bản rõ ban đầu | Chưa chạy | Chưa xác định | Chưa có |
| TH10 | RC4 – chế độ hiển thị từng bước KSA/PRGA | Khóa ngắn hợp lệ | Hiển thị giai đoạn KSA/PRGA, i, j, trạng thái S và byte keystream; kết quả mã hóa vẫn đúng | Chưa chạy | Chưa xác định | Chưa có |
| TH11 | RC4 – khóa không hợp lệ | Khóa rỗng hoặc dài hơn 256 byte | Hiển thị thông báo lỗi, chương trình không bị dừng đột ngột | Chưa chạy | Chưa xác định | Chưa có |
| TH12 | Demo dùng lại keystream | Kịch bản có sẵn của ReuseDemo, dữ liệu ASCII không dấu | C1 XOR C2 bằng P1 XOR P2; chỉ khôi phục trong phạm vi đoạn bản rõ đã biết | Chưa chạy | Chưa xác định | Chưa có |
| TH13 | Lựa chọn menu không hợp lệ | Nhập `99`, chữ cái hoặc bỏ trống | Có thông báo lỗi và quay lại menu | Chưa chạy | Chưa xác định | Chưa có |
| TH14 | Dữ liệu rỗng | Bản rõ rỗng | Có xử lý hoặc thông báo phù hợp, chương trình không bị dừng đột ngột | Chưa chạy | Chưa xác định | Chưa có |
| TH15 | Thoát chương trình | Chọn chức năng thoát | Chương trình kết thúc bình thường | Chưa chạy | Chưa xác định | Chưa có |

**Ghi chú về vector kiểm thử RC4 (TH06–TH08):**

Các giá trị mong đợi được đối chiếu với `tests/rc4-test-vectors.md` của Song Khuyên. Tài liệu này ghi nguồn Wikipedia và RFC 6229. Khi thực hiện kiểm thử, cần đối chiếu với dữ liệu vector trong tài liệu của dự án.

## 4. Danh sách lỗi và vấn đề tích hợp

| Mã lỗi | Mô tả lỗi | Bước tái hiện | Module/người phụ trách | Trạng thái | Xác nhận sau khi sửa |
|---|---|---|---|---|---|
| LI01 | `RC4Test.java` gồm 22 test bị xóa khỏi nhánh `main` tại commit `8129213` ngày 29/11/2026. File được thêm trước đó ở commit `43d923b`. Commit xóa ghi nhận 234 dòng bị xóa. Khi chạy `mvn test` trên `main`, chỉ có 40 test của A51Test và ReuseDemoTest được thực thi, không có RC4Test. | Chạy `git checkout main`, `git pull`, sau đó chạy `mvn test`. Kiểm tra thư mục `src/test/java/vn/edu/dt02/cipher` và lịch sử Git. | Song Khuyên (tác giả phần RC4Test), Thùy Trang (phụ trách bộ kiểm thử chung). | Mới phát hiện; đã soạn nội dung thông báo nhóm, chờ xác nhận việc xóa file có chủ đích hay không. | Chưa xác nhận. Sau khi nhóm thống nhất hướng xử lý, Châu chạy lại `mvn test` và cập nhật kết quả thực tế. |

**Bằng chứng Git liên quan LI01:**

- Commit thêm RC4Test: `43d923b` – `RC4: dùng RC4Listener, thêm RC4Test và vector thử`.
- Commit xóa RC4Test: `8129213` – `Delete src/test/java/vn/edu/dt02/cipher/RC4Test.java`.
- Kiểm tra lịch sử cho thấy commit `8129213` nằm trong lịch sử tổ tiên của `main`.
- Nhánh `origin/feature/rc4` vẫn có file `src/test/java/vn/edu/dt02/cipher/RC4Test.java`.

**Kết luận:** Cần trao đổi với nhóm để xác nhận lý do xóa và thống nhất phương án xử lý. Không tự ý khôi phục hoặc merge nhánh khi chưa có sự thống nhất.

