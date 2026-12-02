# DT02-StreamCipher

**A5/1 and RC4 Stream Cipher Simulation**

## 1. GIỚI THIỆU ĐỀ TÀI

DT02-StreamCipher là dự án mô phỏng hai thuật toán mã hóa dòng A5/1 và RC4 bằng ngôn ngữ lập trình Java.

Dự án được thực hiện với mục đích tìm hiểu nguyên lý hoạt động của các thuật toán mã hóa dòng, quá trình sinh chuỗi khóa (Keystream), mã hóa, giải mã dữ liệu và minh họa một số vấn đề có thể xảy ra khi sử dụng lại cùng một Keystream.

Chương trình được xây dựng dưới dạng ứng dụng chạy trên Console, cho phép người dùng lựa chọn thuật toán và chức năng thông qua hệ thống menu.

## 2. MỤC TIÊU CỦA ĐỀ TÀI

- Tìm hiểu nguyên lý hoạt động của thuật toán mã hóa dòng A5/1.
- Tìm hiểu nguyên lý hoạt động của thuật toán mã hóa dòng RC4.
- Thực hiện sinh Keystream từ khóa đầu vào.
- Thực hiện mã hóa và giải mã dữ liệu.
- Quan sát quá trình hoạt động của thuật toán thông qua chức năng Trace.
- Minh họa hiện tượng sử dụng lại Keystream và khả năng khôi phục một phần dữ liệu khi biết trước bản rõ.
- Xây dựng chương trình có menu điều hướng rõ ràng, dễ sử dụng.

## 3. CÔNG NGHỆ VÀ MÔI TRƯỜNG PHÁT TRIỂN

- Ngôn ngữ lập trình: Java.
- Môi trường phát triển: IntelliJ IDEA.
- Công cụ quản lý và xây dựng dự án: Maven.
- Giao diện chương trình: Console.
- Định dạng dữ liệu: HEX và UTF-8.

**Lưu ý:** Phiên bản JDK và Maven được sử dụng theo cấu hình thực tế của project.

## 4. CÁC CHỨC NĂNG CHÍNH

### 4.1. Thuật toán A5/1

Chương trình cung cấp các chức năng:

- Sinh Keystream: Tạo chuỗi khóa từ khóa đầu vào và độ dài do người dùng lựa chọn.
- Mã hóa: Sử dụng Keystream để mã hóa dữ liệu bản rõ.
- Giải mã: Giải mã dữ liệu từ chuỗi HEX bằng khóa tương ứng.
- Trace: Hiển thị quá trình hoạt động từng bước của thuật toán A5/1, bao gồm trạng thái các thanh ghi và quá trình sinh bit đầu ra.

### 4.2. Thuật toán RC4

Chương trình cung cấp các chức năng:

- Sinh Keystream: Tạo chuỗi khóa RC4 từ khóa đầu vào.
- Mã hóa: Mã hóa dữ liệu bản rõ và xuất kết quả dưới dạng HEX.
- Giải mã: Giải mã dữ liệu HEX bằng khóa tương ứng.
- Trace KSA: Quan sát quá trình khởi tạo và hoán vị mảng trạng thái S.
- Trace PRGA: Quan sát quá trình cập nhật trạng thái và sinh các byte Keystream.

### 4.3. Demo sử dụng lại Keystream (ReuseDemo)

Chức năng này minh họa rủi ro khi sử dụng cùng một Keystream để mã hóa hai bản rõ khác nhau.

Các nội dung được minh họa:

- Nhập hai bản rõ P1 và P2.
- Sử dụng chung một Keystream để mã hóa hai bản rõ.
- Thực hiện XOR giữa hai bản mã.
- So sánh kết quả với XOR giữa hai bản rõ.
- Minh họa khả năng khôi phục một phần bản rõ thứ hai khi biết trước một phần bản rõ thứ nhất.

Đây là dữ liệu mô phỏng phục vụ mục đích học tập.

## 5. HƯỚNG DẪN CÀI ĐẶT VÀ CHẠY CHƯƠNG TRÌNH

### 5.1. Chuẩn bị môi trường

Cần chuẩn bị:

- IntelliJ IDEA.
- JDK tương thích với cấu hình dự án.
- Maven để quản lý và xây dựng dự án.

### 5.2. Các bước chạy chương trình

Bước 1: Mở IntelliJ IDEA.

Bước 2: Chọn Open và mở thư mục project DT02-StreamCipher.

Bước 3: Chờ IntelliJ IDEA đồng bộ Maven và tải các thư viện cần thiết (nếu có).

Bước 4: Mở file Main.java trong thư mục source của dự án.

Bước 5: Nhấn nút Run để khởi chạy chương trình.

Bước 6: Sau khi chương trình hiển thị menu chính, nhập số tương ứng với chức năng muốn sử dụng.

## 6. HƯỚNG DẪN SỬ DỤNG CHƯƠNG TRÌNH

### 6.1. Menu chính

Menu chính gồm các lựa chọn:

| Lựa chọn | Chức năng |
|---|---|
| 1 | Thuật toán A5/1 |
| 2 | Thuật toán RC4 |
| 3 | Demo sử dụng lại Keystream |
| 0 | Thoát chương trình |

Người dùng nhập số tương ứng và nhấn Enter để lựa chọn.

### 6.2. Sử dụng A5/1

Sau khi chọn chức năng A5/1, người dùng có thể lựa chọn:

- Sinh Keystream.
- Mã hóa dữ liệu.
- Giải mã dữ liệu.
- Hiển thị quá trình Trace.

Dữ liệu thử nghiệm đã sử dụng:

- Khóa HEX: 1234567890ABCDEF
- Độ dài Keystream: 16 byte.
- Bản rõ: HELLO WORLD.

Kết quả Keystream đã kiểm thử:

`2119b71597229824084061d38ac1f025`

Kết quả mã hóa bản rõ HELLO WORLD:

`695cfb59d802cf6b5a0c25`

Khi giải mã bằng đúng khóa và bản mã tương ứng, chương trình thu được bản rõ ban đầu: HELLO WORLD.

### 6.3. Sử dụng RC4

Sau khi chọn chức năng RC4, người dùng có thể lựa chọn:

- Sinh Keystream.
- Mã hóa dữ liệu.
- Giải mã dữ liệu.
- Trace KSA.
- Trace PRGA.

Dữ liệu thử nghiệm:

- Khóa HEX: 4B6579.
- Bản rõ: Plaintext.
- Độ dài Keystream: 16 byte.

Kết quả Keystream đã kiểm thử:

`eb9f7781b734ca72a7194a2867b64295`

Kết quả mã hóa:

`bbf316e8d940af0ad3`

Kết quả giải mã thu được:

`Plaintext`

### 6.4. Sử dụng ReuseDemo

Chọn chức năng số 3 tại menu chính.

Chương trình tự động chạy kịch bản minh họa sử dụng lại Keystream với dữ liệu giả lập.

Dữ liệu thử nghiệm:

- P1: HELLO
- P2: WORLD
- Shared Keystream: 12 34 56 78 9A

Kết quả minh họa:

- Equal: true
- Recovered P2 prefix: WOR
- Partial P2: WOR??

Kết quả cho thấy khi sử dụng cùng một Keystream, XOR giữa hai bản mã bằng XOR giữa hai bản rõ. Nếu biết trước một phần bản rõ và các điều kiện phù hợp, có thể khôi phục phần tương ứng của bản rõ còn lại.

## 7. KIỂM THỬ CHƯƠNG TRÌNH

Chương trình đã được chạy kiểm tra các chức năng chính và một số trường hợp nhập dữ liệu không hợp lệ.

| STT | Nội dung kiểm thử | Kết quả |
|---|---|---|
| 1 | Hiển thị menu chính | Đạt |
| 2 | Sinh Keystream A5/1 | Đạt |
| 3 | Mã hóa A5/1 | Đạt |
| 4 | Giải mã A5/1 | Đạt |
| 5 | Trace A5/1 | Đạt |
| 6 | Sinh Keystream RC4 | Đạt |
| 7 | Mã hóa RC4 | Đạt |
| 8 | Giải mã RC4 | Đạt |
| 9 | Trace RC4 | Đạt |
| 10 | Demo sử dụng lại Keystream | Đạt |
| 11 | Nhập lựa chọn menu không hợp lệ | Đạt |
| 12 | Nhập dữ liệu HEX không hợp lệ | Đạt |

Kết quả kiểm thử được ghi nhận thông qua quá trình chạy chương trình và ảnh chụp màn hình Console.

## 8. CẤU TRÚC THƯ MỤC DỰ ÁN

Cấu trúc tổng quát của dự án:

```text
DT02-StreamCipher/
│
├── src/
│   └── Chứa mã nguồn chương trình Java
│
├── tests/
│   └── Chứa dữ liệu và mã kiểm thử của dự án
│
├── evidence/
│   ├── RC4 demo/
│   ├── RC4 test/
│   └── Main_Integration/
│       └── Chứa ảnh minh chứng quá trình tích hợp và kiểm thử Main
│
├── pom.xml
│
└── README.md
```

## 9. KẾT QUẢ ĐẠT ĐƯỢC

Sau quá trình xây dựng và kiểm thử, chương trình đã thực hiện được các chức năng chính:

- Tích hợp thuật toán A5/1 và RC4 vào chương trình thông qua menu chính.
- Sinh Keystream theo độ dài được yêu cầu.
- Thực hiện mã hóa và giải mã dữ liệu.
- Hiển thị quá trình hoạt động của thuật toán thông qua chức năng Trace.
- Minh họa việc sử dụng lại Keystream.
- Có xử lý lựa chọn menu và dữ liệu HEX không hợp lệ.
- Hiển thị kết quả dữ liệu dưới dạng văn bản và HEX.

## 10. LƯU Ý

Dự án được xây dựng nhằm mục đích học tập, nghiên cứu và mô phỏng nguyên lý hoạt động của các thuật toán mã hóa dòng.

Các thuật toán A5/1 và RC4 có những hạn chế về bảo mật và không nên được sử dụng cho các hệ thống bảo mật hiện đại.

