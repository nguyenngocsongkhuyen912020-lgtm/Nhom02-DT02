# ĐỀ TÀI DT02 – MÔ PHỎNG MẬT MÃ DÒNG A5/1 VÀ RC4

Chương trình mô phỏng hai thuật toán mật mã dòng **A5/1** và **RC4** chạy trên Console, hỗ trợ theo dõi quá trình sinh keystream từng bước (Trace), đối chiếu đầu ra RC4 với vector thử chuẩn và minh họa hiện tượng dùng lại keystream ($C_1 \oplus C_2 = P_1 \oplus P_2$).

> **Phạm vi an toàn:** A5/1 và RC4 là các thuật toán mật mã cũ, có nhiều hạn chế về bảo mật và không được khuyến nghị dùng cho hệ thống thực tế. Dự án chỉ sử dụng khóa thử nghiệm và dữ liệu giả lập phục vụ mục đích học tập.

---

## 1. Yêu cầu môi trường & Công nghệ
- **Ngôn ngữ:** Java 21 (`maven.compiler.source` / `target` = 21 theo cấu hình `pom.xml`)
- **Công cụ quản lý & Build:** Apache Maven
- **Thư viện kiểm thử:** JUnit Jupiter 5.10.2
- **Môi trường phát triển & Giao diện:** IntelliJ IDEA, Console (định dạng HEX và UTF-8)

---

## 2. Cấu trúc thư mục dự án

```text
Nhom02-DT02-main/
├── evidence/                           # Ảnh và nhật ký kiểm thử
│   ├── Main_Integration/               # Ảnh kiểm thử tích hợp menu chính
│   │   ├── demo dung lai keystream.png
│   │   ├── giai ma tu HEX A51.png
│   │   ├── giai ma tu HEX RC4.png
│   │   ├── ma hoa van ban RC4.png
│   │   ├── minh chứng ko hợp lệ.png
│   │   ├── mã hóa văn bản A51.png
│   │   ├── RC4_Trace_KSA_PRGA.png
│   │   ├── Sinh keystream A51.png
│   │   ├── Sinh keystream RC4.png
│   │   ├── TH07_RC4_Wiki.png
│   │   ├── TH08_RC4_Secret.png
│   │   ├── TH11_RC4_Invalid_Key.png
│   │   ├── TH14_Empty_Plaintext.png
│   │   ├── thoát chương trình.png
│   │   ├── Trace A51.png
│   │   └── Xem qua trinh tung buoc RC4.png
│   ├── 01-unit-test-62-pass.png
│   ├── RC4Demo_1.jpg
│   ├── RC4Demo_2.jpg
│   ├── RC4Test.jpg
│   ├── ReuseDemo_custom_log.txt
│   ├── ReuseDemo_custom_result.png
│   ├── ReuseDemo_log.txt
│   ├── ReuseDemo_result.png
│   ├── ReuseDemoTest_log.txt
│   ├── ReuseDemoTest_result.png
│   ├── StreamCipher_full_test.png
│   ├── StreamCipher_full_test_log.txt
│   ├── StreamCipher_full_test_result.png
│   └── trace-log.txt
├── src/
│   ├── main/java/vn/edu/dt02/
│   │   ├── cipher/
│   │   │   ├── A51.java
│   │   │   ├── A51State.java
│   │   │   ├── A51Trace.java
│   │   │   ├── A51TraceStep.java
│   │   │   ├── RC4.java
│   │   │   ├── RC4Demo.java
│   │   │   ├── RC4Listener.java
│   │   │   ├── RC4Trace.java
│   │   │   └── TraceDemo.java
│   │   ├── service/
│   │   │   └── ReuseDemo.java
│   │   └── Main.java                   # Điểm khởi chạy chương trình
│   └── test/java/vn/edu/dt02/
│       ├── cipher/
│       │   ├── A51Test.java
│       │   └── RC4Test.java
│       └── service/
│           └── ReuseDemoTest.java
├── tests/
│   └── rc4-test-vectors.md             # Bộ vector kiểm thử RC4
├── .gitignore
├── BAO_CAO_KIEM_THU.md                 # Báo cáo kiểm thử
├── BaoCao_Nhom02_DT02.pdf              # Báo cáo đề tài
├── integration-test-list.md            # Danh sách ca kiểm thử tích hợp
├── packaging-checklist.md              # Danh sách kiểm tra đóng gói
├── pom.xml                             # Cấu hình Maven
├── README.md                           # Hướng dẫn cài đặt và sử dụng
├── Slide_Nhom02_DT02 (2).pptx          # Slide thuyết trình
└── TEST_CASES.md                       # Các ca kiểm thử đơn vị
```

---

## 3. Hướng dẫn cài đặt và chạy dự án

### 3.1. Tải mã nguồn về máy

    git clone https://github.com/nguyenngocsongkhuyen912020-lgtm/Nhom02-DT02.git
    cd Nhom02-DT02

### 3.2. Chạy bộ kiểm thử tự động (Unit Test)
Mở dự án bằng IntelliJ IDEA, mở cửa sổ **Maven** bên cạnh phải → `DT02-StreamCipher` → `Lifecycle` → bấm đúp **`test`** (hoặc chạy lệnh `mvn test` nếu đã cấu hình biến môi trường Maven).
- *Kết quả mong đợi:* **62/62 test case** chạy thành công (`A51Test`: 20, `RC4Test`: 22, `ReuseDemoTest`: 20; `Failures: 0, Errors: 0`).

### 3.3. Chạy chương trình chính
- Trong cây thư mục dự án, mở `src/main/java/vn/edu/dt02/Main.java`.
- Bấm chuột phải vào file `Main.java` và chọn **Run 'Main.main()'**.
- Khi chương trình hiển thị menu Console, nhập số tương ứng để lựa chọn chức năng.

---

## 4. Hướng dẫn sử dụng & Quy ước dữ liệu thử nghiệm

### 4.1. Menu chính

| Lựa chọn | Chức năng |
|---|---|
| 1 | Thuật toán A5/1 (sinh keystream, mã hóa, giải mã, Trace) |
| 2 | Thuật toán RC4 (sinh keystream, mã hóa, giải mã, Trace KSA/PRGA) |
| 3 | Demo sử dụng lại Keystream (ReuseDemo) |
| 0 | Thoát chương trình |

### 4.2. Thuật toán A5/1
- Khóa đầu vào bắt buộc có độ dài **đúng 8 byte** (ví dụ chuỗi UTF-8 `"12345678"` hoặc hex `1234567890ABCDEF`).
- Tham số độ dài keystream truyền vào tính theo **số byte** (1 byte = 8 bit).
- Ví dụ kiểm thử nhanh: Khóa HEX `1234567890ABCDEF`, độ dài 16 byte, bản rõ `HELLO WORLD` → Keystream `2119b71597229824084061d38ac1f025`, bản mã `695cfb59d802cf6b5a0c25`.

### 4.3. Thuật toán RC4
- Khóa đầu vào có độ dài từ **1 đến 256 byte**.
- Các vector thử chuẩn lưu tại `tests/rc4-test-vectors.md`.
- Ví dụ kiểm thử nhanh: Khóa `Key` (HEX `4B6579`), bản rõ `Plaintext`, độ dài 16 byte → Keystream `eb9f7781b734ca72a7194a2867b64295`, bản mã hex `bbf316e8d940af0ad3`.

### 4.4. Demo dùng lại Keystream (ReuseDemo)
- Sử dụng hai bản rõ giả lập mã hóa chung một keystream để kiểm chứng $C_1 \oplus C_2 = P_1 \oplus P_2$ và khôi phục một phần bản rõ khi biết trước đoạn dữ liệu tương ứng.
- Ví dụ mặc định: `P1 = HELLO`, `P2 = WORLD`, keystream `12 34 56 78 9A` → `Equal: true`, `Recovered P2 prefix: WOR`, `Partial P2: WOR??`.

---

## 5. Tài liệu & Kiểm thử
- Chi tiết các ca kiểm thử tích hợp `TH01`–`TH15` và nhật ký lỗi được quản lý tại `integration-test-list.md`.
- Danh sách kiểm tra đóng gói sản phẩm được lưu tại `packaging-checklist.md`.

---

## 6. Video Demo
- Link video demo (`video.mp4`, ~86.8 MB): [https://drive.google.com/drive/folders/1Cy42IXmoS_kqsVD6A5F7PR9gUe2cqGd0?usp=drive_link]
- Thời lượng: ~05:30 (trình bày tổng quan, mô phỏng A5/1, RC4, demo dùng lại keystream, kiểm thử tích hợp và đóng gói).
- Lưu ý: Hai thuật toán A5/1 và RC4 trong đề tài chỉ phục vụ mục đích học tập và nghiên cứu.
