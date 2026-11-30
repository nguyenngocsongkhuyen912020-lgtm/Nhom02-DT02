# Danh sách kiểm thử tích hợp – ĐT02 (A5/1 và RC4)

Người phụ trách: Lê Thị Mỹ Châu (kiểm thử tích hợp, minh chứng, đóng gói).

> **Trạng thái:** KHUNG BẢNG – chưa chạy. Các cột "Kết quả thực tế", "Pass/Fail" và "Minh chứng" chỉ được điền sau khi chạy thật qua `Main.java` đã tích hợp. Không ghi Pass khi chưa chạy.
>
> Số thứ tự mục menu sẽ điền sau khi xem `Main.java` của Quỳnh Trân.

**Môi trường chạy:** JDK `<chờ nhóm chốt>`, Maven `<ghi phiên bản thực tế>`, IntelliJ `<ghi phiên bản>`
**Phiên bản code (commit/nhánh):** `<điền khi chạy>`
**Ngày chạy:** `<điền khi chạy>`

| Mã | Luồng kiểm thử | Dữ liệu đầu vào | Kết quả mong đợi | Kết quả thực tế | Pass/Fail | Minh chứng |
|---|---|---|---|---|---|---|
| TH01 | Chạy chương trình, hiện menu | (không) | Menu có: A5/1, RC4, demo dùng lại keystream, thoát | | | |
| TH02 | A5/1 – sinh keystream | Khóa 8 byte `12345678`, độ dài 2 byte | Sinh đúng 2 byte; chạy lại cùng đầu vào cho cùng kết quả | | | |
| TH03 | A5/1 – mã hóa rồi giải mã | Khóa `12345678`, bản rõ `Hello A5/1` | Giải mã ra đúng `Hello A5/1` | | | |
| TH04 | A5/1 – bật chế độ từng bước | Như TH02 | 16 bước (2 byte × 8 bit); mỗi bước có R1/R2/R3 trước và sau, majority, thanh ghi được dịch, bit keystream | | | |
| TH05 | A5/1 – khóa sai độ dài | Khóa khác 8 byte | Thông báo lỗi dễ hiểu, chương trình không sập | | | |
| TH06 | RC4 – vector Wikipedia | Khóa `Key`, bản rõ `Plaintext` | Bản mã hex `BBF316E8D940AF0AD3` | | | |
| TH07 | RC4 – vector Wikipedia | Khóa `Wiki`, bản rõ `pedia` | Bản mã hex `1021BF0420` | | | |
| TH08 | RC4 – vector Wikipedia | Khóa `Secret`, bản rõ `Attack at dawn` | Bản mã hex `45A01F645FC35B383552544B9BF5` | | | |
| TH09 | RC4 – mã hóa rồi giải mã | Một khóa hợp lệ, một bản rõ bất kỳ | Giải mã ra đúng bản rõ ban đầu | | | |
| TH10 | RC4 – bật chế độ từng bước (KSA/PRGA) | Khóa ngắn | Hiện giai đoạn KSA/PRGA, i, j, trạng thái S, byte keystream; kết quả mã hóa vẫn đúng | | | |
| TH11 | RC4 – khóa sai | Khóa rỗng hoặc dài hơn 256 byte | Thông báo lỗi dễ hiểu, chương trình không sập | | | |
| TH12 | Demo dùng lại keystream | Kịch bản có sẵn của ReuseDemo | C1 XOR C2 bằng P1 XOR P2; chỉ kết luận trong phạm vi đoạn đã biết | | | |
| TH13 | Lựa chọn menu không hợp lệ | `99`, chữ cái, bỏ trống | Có thông báo lỗi và quay lại menu | | | |
| TH14 | Dữ liệu rỗng | Bản rõ rỗng | Có xử lý/thông báo, không sập | | | |
| TH15 | Thoát chương trình | Chọn mục thoát | Thoát bình thường | | | |

**Ghi chú nguồn vector (TH06–TH08):** đối chiếu với `tests/rc4-test-vectors.md` của Song Khuyên (ghi nguồn Wikipedia, RFC 6229). Nếu khác thì theo file đó.

## Danh sách lỗi tích hợp

| Mã lỗi | Mô tả | Bước tái hiện | Thuộc module / người phụ trách | Trạng thái | Xác nhận sau khi sửa |
|---|---|---|---|---|---|
| | | | | | |