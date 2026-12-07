# ĐỀ TÀI ĐT02 – MÔ PHỎNG MẬT MÃ DÒNG A5/1 VÀ RC4

Chương trình mô phỏng hai thuật toán mật mã dòng **A5/1** và **RC4**, hỗ trợ theo dõi quá trình sinh keystream từng bước, đối chiếu đầu ra RC4 với vector thử chuẩn và minh họa hiện tượng dùng lại keystream ($C_1 \oplus C_2 = P_1 \oplus P_2$).

> **Phạm vi an toàn:** A5/1 và RC4 là các thuật toán mật mã cũ, không được khuyến nghị dùng để bảo vệ dữ liệu thực. Dự án chỉ sử dụng khóa thử nghiệm và dữ liệu giả lập phục vụ mục đích học tập.

---

## 1. Yêu cầu môi trường & Công nghệ
- **Ngôn ngữ:** Java 21 (`maven.compiler.source` / `target` = 21 theo cấu hình `pom.xml`)
- **Công cụ quản lý & Build:** Apache Maven
- **Thư viện kiểm thử:** JUnit Jupiter 5.10.2

---

## 2. Cấu trúc thư mục dự án

    DT02-StreamCipher/
    ├── evidence/                  # Ảnh chụp màn hình và log minh chứng kiểm thử
    ├── src/
    │   ├── main/java/vn/edu/dt02/
    │   │   ├── cipher/            # Cài đặt A5/1 (A51, A51State, A51TraceStep) và RC4 (RC4, RC4Listener, RC4Demo)
    │   │   ├── service/           # Mô phỏng tái sử dụng keystream (ReuseDemo)
    │   │   └── Main.java          # Điểm vào chương trình chính
    │   └── test/java/vn/edu/dt02/
    │       ├── cipher/            # Kiểm thử đơn vị A51Test (20 test) và RC4Test (22 test)
    │       └── service/           # Kiểm thử đơn vị ReuseDemoTest (20 test)
    ├── tests/
    │   └── rc4-test-vectors.md    # Vector thử chuẩn của RC4 (nguồn Wikipedia và RFC 6229)
    ├── .gitignore
    ├── integration-test-list.md   # Danh sách kiểm thử tích hợp TH01–TH15 và nhật ký
    ├── packaging-checklist.md     # Danh sách kiểm tra cấu trúc đóng gói sản phẩm
    ├── pom.xml                    # Cấu hình Maven và dependencies
    ├── README.md                  # Hướng dẫn cài đặt, chạy chương trình và kiểm thử
    └── TEST_CASES.md              # Bảng tổng hợp ca kiểm thử đơn vị của nhóm

---

## 3. Hướng dẫn cài đặt và chạy dự án

### 3.1. Tải mã nguồn về máy

    git clone https://github.com/nguyenngocsongkhuyen912020-lgtm/DT02-StreamCipher.git
    cd DT02-StreamCipher

### 3.2. Chạy bộ kiểm thử tự động (Unit Test)
Mở dự án bằng IntelliJ IDEA, mở cửa sổ **Maven** bên cạnh phải → `DT02-StreamCipher` → `Lifecycle` → bấm đúp **`test`** (hoặc chạy lệnh `mvn test` nếu đã cấu hình biến môi trường Maven).
- *Kết quả mong đợi:* **62/62 test case** chạy thành công (`A51Test`: 20, `RC4Test`: 22, `ReuseDemoTest`: 20; `Failures: 0, Errors: 0`).

### 3.3. Chạy chương trình chính
- Trong cây thư mục dự án, mở `src/main/java/vn/edu/dt02/Main.java`.
- Bấm chuột phải vào file `Main.java` và chọn **Run 'Main.main()'**.
- *(Lưu ý hiện trạng: `Main.java` hiện mới chứa khung khởi tạo dự án; giao diện menu tích hợp đầy đủ A5/1, RC4, Trace và ReuseDemo đang được nhóm hoàn thiện).*

---

## 4. Quy ước dữ liệu đầu vào thử nghiệm
- **Thuật toán A5/1:**
    - Khóa đầu vào bắt buộc có độ dài **đúng 8 byte** (ví dụ chuỗi UTF-8 `"12345678"`).
    - Tham số độ dài keystream truyền vào được tính theo **số byte** (1 byte = 8 bit).
- **Thuật toán RC4:**
    - Khóa đầu vào có độ dài từ **1 đến 256 byte**.
    - Các vector thử chuẩn được lưu tại `tests/rc4-test-vectors.md` (ví dụ khóa `Key`, bản rõ `Plaintext` → bản mã hex `BBF316E8D940AF0AD3`).
- **Demo dùng lại Keystream:**
    - Sử dụng hai bản rõ giả lập mã hóa chung một chuỗi khóa để kiểm chứng $C_1 \oplus C_2 = P_1 \oplus P_2$ và khôi phục một phần bản rõ khi biết trước một đoạn dữ liệu tương ứng.