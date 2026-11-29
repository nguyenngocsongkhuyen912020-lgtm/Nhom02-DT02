# TEST CASES – DT02 STREAM CIPHER

## 1. A51
| STT | Nội dung kiểm thử | Kết quả |
|---|---|---|
| 1 | Khởi tạo thuật toán A51 | PASS |
| 2 | Sinh keystream | PASS |
| 3 | Mã hóa dữ liệu | PASS |
| 4 | Giải mã dữ liệu | PASS |
| 5 | Kiểm tra đầu vào không hợp lệ | PASS |

## 2. RC4
| STT | Nội dung kiểm thử | Kết quả |
|---|---|---|
| 1 | Vector Wikipedia | PASS |
| 2 | Vector RFC 6229 | PASS |
| 3 | Mã hóa và giải mã | PASS |
| 4 | Reset và tiếp tục keystream | PASS |
| 5 | Kiểm tra khóa không hợp lệ | PASS |
| 6 | Kiểm tra listener | PASS |
| 7 | Kiểm tra chuyển đổi Hex | PASS |

## 3. Kết quả chạy kiểm thử
- A51Test: 20 tests
- RC4Test: 22 tests
- ReuseDemoTest: 20 tests
- Tổng: 62 tests
- Failures: 0
- Errors: 0
- Skipped: 0
- Build: SUCCESS


## 3. Test Cases - ReuseDemo

| Mã TC | Nội dung kiểm thử | Dữ liệu / Điều kiện kiểm thử | Kết quả mong đợi | Kết quả |
|---|---|---|---|---|
| TC01 | XOR hai mảng byte | A = [0F, 55], B = [33, 0F] | Kết quả [3C, 5A] | PASS |
| TC02 | XOR mảng với chính nó | [12, 34, 56] XOR chính nó | Mảng kết quả [00, 00, 00] | PASS |
| TC03 | XOR hai mảng khác độ dài | Mảng [1, 2] và [3] | Ném IllegalArgumentException | PASS |
| TC04 | XOR dữ liệu null | Một trong hai mảng là null | Ném IllegalArgumentException | PASS |
| TC05 | Kiểm tra bản mã mẫu | HELLO với keystream [12, 34, 56, 78, 9A] | Bản mã [5A, 71, 1A, 34, D5] | PASS |
| TC06 | Mã hóa và giải mã bằng XOR | Mã hóa HELLO rồi XOR lần nữa với cùng keystream | Khôi phục đúng HELLO ban đầu | PASS |
| TC07 | Keystream dài hơn bản rõ | Plaintext [10, 20], key [01, 02, 03] | Kết quả [11, 22] | PASS |
| TC08 | Keystream quá ngắn | HELLO với keystream chỉ có 2 byte | Ném IllegalArgumentException | PASS |
| TC09 | Mã hóa dữ liệu null | Plaintext hoặc keystream là null | Ném IllegalArgumentException | PASS |
| TC10 | Kiểm tra tính chất tái sử dụng keystream | Mã hóa HELLO và WORLD bằng cùng keystream | C1 XOR C2 = P1 XOR P2 | PASS |
| TC11 | Hai bản mã khác độ dài | C1 = [12, 34, 56], C2 = [01, 02] | So sánh phần chung, kết quả [13, 36] | PASS |
| TC12 | Khôi phục một phần bản rõ | Biết trước HEL của bản rõ thứ nhất | Khôi phục được WOR của bản rõ thứ hai | PASS |
| TC13 | Bản rõ đã biết vượt độ dài chung | Hai mảng dài 2 byte, dữ liệu đã biết dài 3 byte | Ném IllegalArgumentException | PASS |
| TC14 | Kiểm tra dữ liệu rỗng | Các mảng byte có độ dài 0 | Các phép xử lý trả về mảng rỗng | PASS |
| TC15 | Chuyển byte sang Hex | [00, 0F, FF] | Chuỗi "00 0F FF" | PASS |
| TC16 | Chạy kịch bản mặc định | Gọi runDemo() | Không phát sinh ngoại lệ | PASS |
| TC17 | Chạy kịch bản tùy chỉnh khác độ dài | CAT, HOUSE, keystream mẫu, độ dài đã biết 2 | Không phát sinh ngoại lệ | PASS |
| TC18 | Độ dài bản rõ đã biết âm | knownLength = -1 | Ném IllegalArgumentException | PASS |
| TC19 | Độ dài bản rõ đã biết vượt giới hạn | Hai bản rõ dài 3 ký tự, knownLength = 4 | Ném IllegalArgumentException | PASS |
| TC20 | Dữ liệu đầu vào null | Một trong plaintext, plaintext thứ hai hoặc keystream là null | Ném IllegalArgumentException | PASS |

### Kết quả kiểm thử ReuseDemo

- Tổng số test: 20
- Số test thành công: 20
- Số test thất bại: 0
- Số test lỗi: 0
- Trạng thái: PASS
