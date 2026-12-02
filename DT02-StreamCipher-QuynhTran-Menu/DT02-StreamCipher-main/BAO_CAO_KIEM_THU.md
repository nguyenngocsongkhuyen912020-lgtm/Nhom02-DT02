# BÁO CÁO KIỂM THỬ VÀ TÍCH HỢP CHƯƠNG TRÌNH
## ĐỀ TÀI: DT02 – STREAM CIPHER

---

## 1. THÔNG TIN CHUNG

| Nội dung | Thông tin |
|---|---|
| Tên đề tài | DT02 – Stream Cipher |
| Tên chương trình | DT02-StreamCipher |
| Nội dung | Mô phỏng thuật toán mã hóa dòng A5/1 và RC4 |
| Ngôn ngữ lập trình | Java |
| Môi trường phát triển | IntelliJ IDEA |
| Công cụ quản lý dự án | Maven |
| Giao diện chương trình | Console |
| Người thực hiện | Quỳnh Trân |
| Phần công việc phụ trách | Main.java, menu và tích hợp chương trình |

## 2. MỤC ĐÍCH KIỂM THỬ

Báo cáo được thực hiện nhằm ghi nhận quá trình kiểm tra hoạt động của chương trình DT02-StreamCipher sau khi xây dựng và tích hợp các module chức năng.

Các mục tiêu cụ thể:

- Kiểm tra khả năng khởi chạy chương trình thông qua file Main.java.
- Kiểm tra khả năng hiển thị và điều hướng của menu chính.
- Kiểm tra khả năng kết nối giữa Main.java với các module A51.java, RC4.java và ReuseDemo.java.
- Kiểm tra hoạt động của các chức năng sinh Keystream, mã hóa và giải mã.
- Kiểm tra chức năng Trace nhằm quan sát quá trình hoạt động của thuật toán.
- Kiểm tra kết quả đầu ra dưới dạng văn bản và HEX.
- Kiểm tra khả năng xử lý các lựa chọn menu không hợp lệ.
- Kiểm tra khả năng phát hiện và thông báo dữ liệu HEX không hợp lệ.
- Ghi nhận các vấn đề phát sinh trong quá trình tích hợp để phục vụ việc hoàn thiện chương trình.

## 3. PHẠM VI KIỂM THỬ

Phạm vi kiểm thử tập trung vào phần điều phối chương trình, menu và khả năng tích hợp các module.

### 3.1. Kiểm thử chương trình chính

- Khởi chạy chương trình từ Main.java.
- Hiển thị menu chính.
- Tiếp nhận lựa chọn của người dùng.
- Điều hướng đến đúng chức năng tương ứng.
- Xử lý lựa chọn không hợp lệ.
- Thoát chương trình.

### 3.2. Kiểm thử module A5/1

- Sinh Keystream.
- Mã hóa dữ liệu.
- Giải mã dữ liệu từ HEX.
- Hiển thị quá trình Trace.

### 3.3. Kiểm thử module RC4

- Sinh Keystream.
- Mã hóa dữ liệu.
- Giải mã dữ liệu từ HEX.
- Hiển thị quá trình KSA và PRGA.

### 3.4. Kiểm thử module ReuseDemo

- Hiển thị dữ liệu đầu vào.
- Thực hiện mã hóa hai bản rõ bằng cùng một Keystream.
- So sánh kết quả XOR giữa hai bản mã và hai bản rõ.
- Minh họa khả năng khôi phục một phần dữ liệu.
- Hiển thị các giới hạn của phương pháp.

### 3.5. Kiểm thử dữ liệu đầu vào

- Nhập lựa chọn menu không hợp lệ.
- Nhập chuỗi HEX có định dạng không hợp lệ.
- Kiểm tra thông báo lỗi do chương trình hiển thị.

**Lưu ý:** Báo cáo này ghi nhận các trường hợp đã chạy kiểm tra thực tế. Những trường hợp chưa thực hiện được liệt kê riêng ở phần vấn đề còn tồn tại.

## 4. MÔI TRƯỜNG VÀ PHƯƠNG PHÁP KIỂM THỬ

### 4.1. Môi trường kiểm thử

| Thành phần | Thông tin |
|---|---|
| Ngôn ngữ lập trình | Java |
| IDE | IntelliJ IDEA |
| Công cụ quản lý | Maven |
| Giao diện | Console |
| Dữ liệu đầu vào | Chuỗi văn bản, chuỗi HEX |
| Dữ liệu đầu ra | Văn bản và HEX |

Phiên bản JDK và Maven cụ thể sử dụng theo cấu hình của project.

### 4.2. Phương pháp kiểm thử

Chương trình được kiểm thử chủ yếu bằng phương pháp kiểm thử thủ công.

Người kiểm thử thực hiện các thao tác:

1. Khởi chạy chương trình.
2. Quan sát menu chính.
3. Nhập lựa chọn tương ứng.
4. Cung cấp dữ liệu đầu vào.
5. Quan sát kết quả chương trình trả về.
6. Đối chiếu kết quả với dữ liệu mong đợi.
7. Ghi nhận các trường hợp đạt yêu cầu và các vấn đề cần kiểm tra thêm.

Các kết quả được ghi nhận thông qua Console và ảnh chụp màn hình.

## 5. DỮ LIỆU KIỂM THỬ

### 5.1. Dữ liệu kiểm thử A5/1

| Trường dữ liệu | Giá trị |
|---|---|
| Khóa HEX | `1234567890ABCDEF` |
| Độ dài Keystream | 16 byte |
| Bản rõ | `HELLO WORLD` |

Kết quả Keystream:

`2119b71597229824084061d38ac1f025`

Kết quả mã hóa:

`695cfb59d802cf6b5a0c25`

Kết quả giải mã:

`HELLO WORLD`

### 5.2. Dữ liệu kiểm thử RC4

| Trường dữ liệu | Giá trị |
|---|---|
| Khóa HEX | `4B6579` |
| Bản rõ | `Plaintext` |
| Độ dài Keystream | 16 byte |

Kết quả Keystream:

`eb9f7781b734ca72a7194a2867b64295`

Kết quả mã hóa:

`bbf316e8d940af0ad3`

Kết quả giải mã:

`Plaintext`

### 5.3. Dữ liệu kiểm thử ReuseDemo

| Trường dữ liệu | Giá trị |
|---|---|
| Bản rõ P1 | `HELLO` |
| Bản rõ P2 | `WORLD` |
| Shared Keystream | `12 34 56 78 9A` |

Các dữ liệu trên được sử dụng để minh họa hiện tượng sử dụng lại Keystream.

## 6. CHI TIẾT CÁC TRƯỜNG HỢP KIỂM THỬ

### 6.1. Kiểm thử khởi chạy chương trình và menu chính

**Mã kiểm thử:** TC01

**Mục đích:**

Kiểm tra khả năng khởi chạy chương trình và hiển thị menu chính.

**Các bước thực hiện:**

1. Mở project DT02-StreamCipher bằng IntelliJ IDEA.
2. Mở file Main.java.
3. Nhấn Run để khởi chạy chương trình.
4. Quan sát nội dung hiển thị trên Console.

**Kết quả mong đợi:**

- Chương trình khởi chạy thành công.
- Menu chính được hiển thị.
- Các lựa chọn chức năng được trình bày rõ ràng.

**Kết quả thực tế:**

Chương trình hiển thị menu chính với các lựa chọn:

- A5/1.
- RC4.
- Demo sử dụng lại Keystream.
- Thoát chương trình.

**Đánh giá:** ĐẠT.

### 6.2. Kiểm thử điều hướng menu A5/1

**Mã kiểm thử:** TC02

**Mục đích:**

Kiểm tra khả năng lựa chọn và truy cập các chức năng của A5/1 từ menu chính.

**Các bước thực hiện:**

1. Chọn chức năng A5/1 tại menu chính.
2. Quan sát menu chức năng A5/1.
3. Lần lượt lựa chọn các thao tác sinh Keystream, mã hóa, giải mã và Trace.

**Kết quả mong đợi:**

Chương trình hiển thị đúng menu A5/1 và cho phép truy cập các chức năng tương ứng.

**Kết quả thực tế:**

Các chức năng A5/1 đã được truy cập và chạy thử thành công.

**Đánh giá:** ĐẠT.

### 6.3. Kiểm thử sinh Keystream A5/1

**Mã kiểm thử:** TC03

**Mục đích:**

Kiểm tra khả năng nhận khóa đầu vào và sinh Keystream theo độ dài yêu cầu.

**Dữ liệu đầu vào:**

- Khóa HEX: `1234567890ABCDEF`
- Độ dài: 16 byte.

**Kết quả mong đợi:**

Chương trình tạo và hiển thị Keystream dưới dạng HEX.

**Kết quả thực tế:**

`2119b71597229824084061d38ac1f025`

**Đánh giá:** ĐẠT.

### 6.4. Kiểm thử mã hóa A5/1

**Mã kiểm thử:** TC04

**Mục đích:**

Kiểm tra khả năng sử dụng khóa để mã hóa dữ liệu bản rõ.

**Dữ liệu đầu vào:**

- Khóa HEX: `1234567890ABCDEF`
- Bản rõ: `HELLO WORLD`.

**Kết quả mong đợi:**

Chương trình mã hóa dữ liệu và trả về kết quả dưới dạng HEX.

**Kết quả thực tế:**

`695cfb59d802cf6b5a0c25`

**Đánh giá:** ĐẠT.

### 6.5. Kiểm thử giải mã A5/1

**Mã kiểm thử:** TC05

**Mục đích:**

Kiểm tra khả năng giải mã bản mã đã được tạo bằng A5/1.

**Dữ liệu đầu vào:**

- Khóa HEX: `1234567890ABCDEF`
- Cipher HEX: `695cfb59d802cf6b5a0c25`.

**Kết quả mong đợi:**

Chương trình giải mã và khôi phục lại dữ liệu bản rõ ban đầu.

**Kết quả thực tế:**

- Bản rõ: `HELLO WORLD`.
- Plaintext HEX: `48454c4c4f20574f524c44`.

**Đánh giá:** ĐẠT.

### 6.6. Kiểm thử Trace A5/1

**Mã kiểm thử:** TC06

**Mục đích:**

Kiểm tra chức năng hiển thị quá trình hoạt động từng bước của thuật toán A5/1.

**Các bước thực hiện:**

1. Chọn A5/1.
2. Chọn chức năng Trace.
3. Nhập khóa HEX.
4. Quan sát các bước được hiển thị trên Console.

**Kết quả mong đợi:**

Chương trình hiển thị thông tin quá trình hoạt động, bao gồm trạng thái các thanh ghi, bit điều khiển và bit đầu ra.

**Kết quả thực tế:**

Console hiển thị quá trình hoạt động từng bước của A5/1, bao gồm trạng thái R1, R2, R3, majority, quá trình dịch chuyển và bit đầu ra.

**Đánh giá:** ĐẠT.

### 6.7. Kiểm thử điều hướng menu RC4

**Mã kiểm thử:** TC07

**Mục đích:**

Kiểm tra khả năng truy cập các chức năng RC4 từ menu chính.

**Các bước thực hiện:**

1. Quay lại menu chính.
2. Chọn RC4.
3. Quan sát menu chức năng RC4.
4. Lần lượt lựa chọn các chức năng.

**Kết quả mong đợi:**

Menu RC4 hiển thị đầy đủ các lựa chọn và cho phép người dùng thực hiện các thao tác tương ứng.

**Kết quả thực tế:**

Các chức năng RC4 đã được truy cập và chạy thử.

**Đánh giá:** ĐẠT.

### 6.8. Kiểm thử sinh Keystream RC4

**Mã kiểm thử:** TC08

**Mục đích:**

Kiểm tra khả năng sinh Keystream từ khóa RC4.

**Dữ liệu đầu vào:**

- Khóa HEX: `4B6579`.
- Độ dài: 16 byte.

**Kết quả mong đợi:**

Chương trình tạo ra 16 byte Keystream và hiển thị dưới dạng HEX.

**Kết quả thực tế:**

`eb9f7781b734ca72a7194a2867b64295`

**Đánh giá:** ĐẠT.

### 6.9. Kiểm thử mã hóa RC4

**Mã kiểm thử:** TC09

**Mục đích:**

Kiểm tra khả năng mã hóa dữ liệu bản rõ bằng thuật toán RC4.

**Dữ liệu đầu vào:**

- Khóa HEX: `4B6579`.
- Bản rõ: `Plaintext`.

**Kết quả mong đợi:**

Chương trình trả về bản mã dưới dạng HEX.

**Kết quả thực tế:**

`bbf316e8d940af0ad3`

**Đánh giá:** ĐẠT.

### 6.10. Kiểm thử giải mã RC4

**Mã kiểm thử:** TC10

**Mục đích:**

Kiểm tra khả năng giải mã bản mã RC4.

**Dữ liệu đầu vào:**

- Khóa HEX: `4B6579`.
- Cipher HEX: `bbf316e8d940af0ad3`.

**Kết quả mong đợi:**

Chương trình khôi phục được bản rõ ban đầu.

**Kết quả thực tế:**

- Bản rõ: `Plaintext`.
- Plaintext HEX: `506c61696e74657874`.

**Đánh giá:** ĐẠT.

### 6.11. Kiểm thử Trace RC4

**Mã kiểm thử:** TC11

**Mục đích:**

Kiểm tra khả năng hiển thị quá trình hoạt động của RC4 thông qua hai giai đoạn KSA và PRGA.

**Các bước thực hiện:**

1. Chọn RC4.
2. Truy cập chức năng Trace KSA và PRGA.
3. Nhập khóa HEX `4B6579`.
4. Nhập độ dài Keystream 16 byte.
5. Quan sát thông tin hiển thị trên Console.

**Kết quả mong đợi:**

- Trace KSA thể hiện quá trình khởi tạo và hoán vị mảng trạng thái S.
- Trace PRGA thể hiện quá trình cập nhật trạng thái và sinh các byte Keystream.
- Thông tin hiển thị giúp phân biệt được hai giai đoạn.

**Kết quả thực tế:**

Chức năng Trace RC4 đã được chạy. Tuy nhiên, trong quá trình quan sát, nội dung hiển thị ở hai lựa chọn Trace có dấu hiệu giống nhau.

**Đánh giá:** CẦN KIỂM TRA THÊM.

**Vấn đề cần xác minh:**

- Hai lựa chọn có đang gọi đúng hai phương thức riêng biệt hay không.
- Nội dung Trace KSA và Trace PRGA có được phân tách đúng hay không.
- Kết quả hiển thị có phản ánh đúng từng giai đoạn của thuật toán hay không.

### 6.12. Kiểm thử chức năng ReuseDemo

**Mã kiểm thử:** TC12

**Mục đích:**

Kiểm tra khả năng tích hợp và chạy chức năng minh họa sử dụng lại Keystream.

**Dữ liệu đầu vào:**

- P1: `HELLO`.
- P2: `WORLD`.
- Shared Keystream: `12 34 56 78 9A`.

**Kết quả mong đợi:**

Chương trình hiển thị các bước nhập dữ liệu, mã hóa, so sánh XOR, khôi phục một phần dữ liệu và giới hạn của phương pháp.

**Kết quả thực tế:**

Chương trình hiển thị:

- C1 XOR C2: `1F 0A 1E 00 0B`.
- P1 XOR P2: `1F 0A 1E 00 0B`.
- Equal: `true`.
- Recovered P2 prefix: `WOR`.
- Partial P2: `WOR??`.

Chương trình tiếp tục hiển thị các giới hạn của phương pháp khôi phục dữ liệu.

**Đánh giá:** ĐẠT.

### 6.13. Kiểm thử lựa chọn menu không hợp lệ

**Mã kiểm thử:** TC13

**Mục đích:**

Kiểm tra khả năng xử lý khi người dùng nhập lựa chọn không nằm trong danh sách menu.

**Dữ liệu đầu vào:**

`9`

**Kết quả mong đợi:**

Chương trình không thực hiện chức năng sai và hiển thị thông báo yêu cầu người dùng chọn lại.

**Kết quả thực tế:**

Chương trình hiển thị:

`Lua chon khong hop le. Vui long chon lai.`

**Đánh giá:** ĐẠT.

### 6.14. Kiểm thử dữ liệu HEX không hợp lệ trong A5/1

**Mã kiểm thử:** TC14

**Mục đích:**

Kiểm tra khả năng phát hiện chuỗi HEX có định dạng không hợp lệ.

**Dữ liệu đầu vào:**

`123`

**Kết quả mong đợi:**

Chương trình phát hiện dữ liệu HEX không hợp lệ và hiển thị thông báo lỗi.

**Kết quả thực tế:**

Chương trình hiển thị:

`Du lieu khong hop le: Chuỗi hex không hợp lệ`

**Đánh giá:** ĐẠT.

### 6.15. Kiểm thử dữ liệu HEX không hợp lệ trong RC4

**Mã kiểm thử:** TC15

**Mục đích:**

Kiểm tra khả năng xử lý dữ liệu HEX không hợp lệ khi sử dụng RC4.

**Dữ liệu đầu vào:**

`123`

**Kết quả mong đợi:**

Chương trình phát hiện chuỗi HEX không hợp lệ và thông báo cho người dùng.

**Kết quả thực tế:**

Chương trình hiển thị:

`Du lieu khong hop le: Chuỗi hex không hợp lệ`

**Đánh giá:** ĐẠT.

## 7. BẢNG TỔNG HỢP KẾT QUẢ KIỂM THỬ

| Mã | Nội dung kiểm thử | Kết quả |
|---|---|---|
| TC01 | Khởi chạy và hiển thị menu chính | Đạt |
| TC02 | Điều hướng menu A5/1 | Đạt |
| TC03 | Sinh Keystream A5/1 | Đạt |
| TC04 | Mã hóa A5/1 | Đạt |
| TC05 | Giải mã A5/1 | Đạt |
| TC06 | Trace A5/1 | Đạt |
| TC07 | Điều hướng menu RC4 | Đạt |
| TC08 | Sinh Keystream RC4 | Đạt |
| TC09 | Mã hóa RC4 | Đạt |
| TC10 | Giải mã RC4 | Đạt |
| TC11 | Trace RC4 | Cần kiểm tra thêm |
| TC12 | Demo ReuseDemo | Đạt |
| TC13 | Lựa chọn menu không hợp lệ | Đạt |
| TC14 | HEX không hợp lệ trong A5/1 | Đạt |
| TC15 | HEX không hợp lệ trong RC4 | Đạt |

**Tổng hợp:**

- Số trường hợp kiểm thử: 15.
- Đạt: 14.
- Cần kiểm tra thêm: 1.
- Chưa có kết quả kiểm thử tự động toàn bộ dự án.

## 8. CÁC VẤN ĐỀ TÍCH HỢP VÀ TRẠNG THÁI XỬ LÝ

### 8.1. Lựa chọn menu không hợp lệ

- Hiện tượng: Người dùng nhập số không thuộc danh sách menu.
- Kết quả: Chương trình hiển thị thông báo lựa chọn không hợp lệ.
- Trạng thái: Đã kiểm tra, hoạt động đúng trong trường hợp thử nghiệm.

### 8.2. Dữ liệu HEX không hợp lệ

- Hiện tượng: Người dùng nhập chuỗi HEX có số lượng ký tự không phù hợp.
- Kết quả: Chương trình hiển thị thông báo dữ liệu không hợp lệ.
- Trạng thái: Đã kiểm tra trong A5/1 và RC4, hoạt động đúng trong trường hợp thử nghiệm.

### 8.3. Nội dung Trace RC4

- Hiện tượng: Nội dung hiển thị ở hai lựa chọn Trace KSA và PRGA có dấu hiệu giống nhau.
- Ảnh hưởng: Người dùng có thể khó phân biệt hai giai đoạn hoạt động.
- Hướng xử lý: Kiểm tra lại phương thức được gọi trong từng lựa chọn và đối chiếu nội dung Trace.
- Trạng thái: Chưa xác nhận nguyên nhân và chưa xác nhận đã xử lý.

### 8.4. Các trường hợp cần kiểm thử bổ sung

Một số trường hợp chưa được kiểm tra đầy đủ:

- Nhập dữ liệu đầu vào rỗng.
- Nhập ký tự không phải số tại menu.
- Kiểm tra giới hạn độ dài khóa.
- Kiểm tra giới hạn độ dài dữ liệu.
- Kiểm tra các trường hợp ngoại lệ phát sinh từ module.
- Chạy kiểm thử tự động toàn bộ dự án.

Các trường hợp này cần được kiểm tra bổ sung trước khi xác nhận hoàn thiện toàn bộ chương trình.

## 9. MINH CHỨNG KIỂM THỬ

Các ảnh chụp màn hình kết quả chạy chương trình được lưu trong thư mục:

`evidence/Main_Integration/`

Minh chứng cần thể hiện các nội dung:

1. Menu chính.
2. Sinh Keystream A5/1.
3. Mã hóa A5/1.
4. Giải mã A5/1.
5. Trace A5/1.
6. Sinh Keystream RC4.
7. Mã hóa RC4.
8. Giải mã RC4.
9. Trace KSA RC4.
10. Trace PRGA RC4.
11. Demo ReuseDemo.
12. Lựa chọn menu không hợp lệ.
13. Dữ liệu HEX không hợp lệ.

Ảnh minh chứng cần thể hiện rõ dữ liệu đầu vào và kết quả hiển thị trên Console.

## 10. ĐÁNH GIÁ CHUNG

Qua quá trình kiểm thử thủ công, chương trình đã thực hiện được các luồng chức năng chính:

- Khởi chạy chương trình thông qua Main.java.
- Hiển thị menu và điều hướng chức năng.
- Tích hợp và gọi các module A5/1, RC4 và ReuseDemo.
- Sinh Keystream.
- Mã hóa và giải mã dữ liệu.
- Hiển thị Trace A5/1.
- Chạy chức năng minh họa sử dụng lại Keystream.
- Xử lý một số trường hợp dữ liệu đầu vào không hợp lệ.

Bên cạnh các chức năng đã kiểm tra đạt yêu cầu, nội dung Trace RC4 cần được xác minh thêm để đảm bảo hai giai đoạn KSA và PRGA được hiển thị chính xác và dễ phân biệt.

## 11. KẾT LUẬN

Quá trình kiểm thử đã giúp đánh giá khả năng hoạt động của chương trình DT02-StreamCipher sau khi tích hợp các module chức năng vào Main.java.

Các chức năng chính đã được chạy thử và ghi nhận kết quả cụ thể. Chương trình có khả năng tiếp nhận lựa chọn từ người dùng, điều hướng đến các chức năng tương ứng và hiển thị kết quả trên Console.

Các trường hợp nhập lựa chọn menu không hợp lệ và dữ liệu HEX không hợp lệ đã được kiểm tra.

Tuy nhiên, cần tiếp tục xác minh chức năng Trace RC4 và thực hiện thêm các trường hợp kiểm thử biên trước khi kết luận toàn bộ chương trình đã hoàn thiện.

Báo cáo này là tài liệu ghi nhận quá trình kiểm thử và tích hợp, phục vụ việc đánh giá và bàn giao sản phẩm của đề tài.

---

**Người thực hiện:** Quỳnh Trân

**Dự án:** DT02-StreamCipher

**Tài liệu:** Báo cáo kiểm thử và tích hợp chương trình
