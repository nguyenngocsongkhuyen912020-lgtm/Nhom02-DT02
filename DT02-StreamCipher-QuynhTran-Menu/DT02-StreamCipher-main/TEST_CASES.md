# TEST CASES – DT02 STREAM CIPHER

## 1. A5/1 – A51Test

Tổng số: **20 test case**.

| Mã TC | Test method | Mục tiêu kiểm thử | Dữ liệu đầu vào / Điều kiện | Kết quả mong đợi | Kết quả thực tế | Trạng thái |
|---|---|---|---|---|---|---|
| TC-A51-01 | `testEncryptDecrypt` | Kiểm tra mã hóa và giải mã dữ liệu | Khóa hợp lệ `12345678`; bản rõ `Hello A5/1` | Giải mã bản mã khôi phục đúng bản rõ ban đầu | Test chạy thành công; assertion xác nhận bản rõ được khôi phục | PASS |
| TC-A51-02 | `testKeystreamLength` | Kiểm tra độ dài keystream | Khóa hợp lệ; yêu cầu sinh keystream với độ dài chỉ định | Keystream có đúng độ dài yêu cầu | Test chạy thành công; assertion về độ dài đạt | PASS |
| TC-A51-03 | `testSameKeyProducesSameKeystream` | Kiểm tra tính ổn định của keystream với cùng khóa | Sinh keystream hai lần bằng cùng khóa | Hai keystream giống nhau | Test chạy thành công; hai keystream giống nhau | PASS |
| TC-A51-04 | `testTraceGeneration` | Kiểm tra tạo trace khi bật theo dõi | Bật trace và thực hiện thuật toán | Trace được tạo và ghi nhận các bước | Test chạy thành công; trace được tạo | PASS |
| TC-A51-05 | `testTraceDisabled` | Kiểm tra chế độ trace không được bật | Thực hiện thuật toán khi trace tắt | Không ghi nhận trace | Test chạy thành công; không có trace | PASS |
| TC-A51-06 | `testDisableTrace` | Kiểm tra chức năng tắt trace | Bật trace rồi tắt trace | Trace ngừng được ghi nhận | Test chạy thành công; trace được tắt | PASS |
| TC-A51-07 | `testNullKeyRejected` | Kiểm tra từ chối khóa null | Khóa: `null` | Từ chối khóa và phát sinh ngoại lệ phù hợp | Test xác nhận khóa null bị từ chối | PASS |
| TC-A51-08 | `testShortKeyRejected` | Kiểm tra từ chối khóa quá ngắn | Khóa dài 7 byte | Từ chối khóa không đủ 8 byte | Test xác nhận khóa ngắn bị từ chối | PASS |
| TC-A51-09 | `testLongKeyRejected` | Kiểm tra từ chối khóa quá dài | Khóa dài 9 byte | Từ chối khóa không đúng 8 byte | Test xác nhận khóa dài bị từ chối | PASS |
| TC-A51-10 | `testNegativeKeystreamLengthRejected` | Kiểm tra độ dài keystream âm | Độ dài yêu cầu: `-1` | Phát sinh ngoại lệ phù hợp | Test xác nhận độ dài âm bị từ chối | PASS |
| TC-A51-11 | `testZeroKeystreamLength` | Kiểm tra độ dài keystream bằng 0 | Độ dài yêu cầu: `0` | Trả về mảng keystream rỗng | Test xác nhận kết quả có độ dài 0 | PASS |
| TC-A51-12 | `testEncryptNullRejected` | Kiểm tra mã hóa dữ liệu null | Dữ liệu đầu vào: `null` | Từ chối dữ liệu null | Test xác nhận dữ liệu null bị từ chối | PASS |
| TC-A51-13 | `testDecryptNullRejected` | Kiểm tra giải mã dữ liệu null | Dữ liệu đầu vào: `null` | Từ chối dữ liệu null | Test xác nhận dữ liệu null bị từ chối | PASS |
| TC-A51-14 | `testEncryptEmptyData` | Kiểm tra mã hóa dữ liệu rỗng | Mảng byte rỗng | Trả về kết quả rỗng | Test xác nhận kết quả có độ dài 0 | PASS |
| TC-A51-15 | `testDecryptEmptyData` | Kiểm tra giải mã dữ liệu rỗng | Mảng byte rỗng | Trả về kết quả rỗng | Test xác nhận kết quả có độ dài 0 | PASS |
| TC-A51-16 | `testRegisterLengths` | Kiểm tra độ dài ba thanh ghi A5/1 | Kiểm tra các thanh ghi trạng thái | Độ dài lần lượt là 19, 22 và 23 bit | Test xác nhận độ dài 19, 22 và 23 bit | PASS |
| TC-A51-17 | `testRegisterBitsAreBinary` | Kiểm tra giá trị bit trong thanh ghi | Kiểm tra các phần tử của ba thanh ghi | Mỗi phần tử chỉ có giá trị `0` hoặc `1` | Test xác nhận các phần tử đều là bit nhị phân | PASS |
| TC-A51-18 | `testCurrentStateReturnsDefensiveCopy` | Kiểm tra getter trạng thái trả về bản sao | Lấy trạng thái hiện tại rồi thay đổi mảng nhận được | Thay đổi bản sao không ảnh hưởng trạng thái nội bộ | Test xác nhận trạng thái nội bộ không bị thay đổi | PASS |
| TC-A51-19 | `testTraceReturnsDefensiveCopy` | Kiểm tra getter trace trả về bản sao | Lấy trace rồi thay đổi dữ liệu nhận được | Thay đổi bản sao không ảnh hưởng trace nội bộ | Test xác nhận trace nội bộ không bị thay đổi | PASS |
| TC-A51-20 | `testEnableTraceClearsPreviousTrace` | Kiểm tra bật trace sẽ xóa trace cũ | Tạo trace trước đó rồi bật trace lại | Trace cũ được xóa | Test xác nhận trace cũ được xóa | PASS |

## 2. RC4 – RC4Test

Tổng số: **22 test case**.

| Mã TC | Test method | Mục tiêu kiểm thử | Dữ liệu đầu vào / Điều kiện | Kết quả mong đợi | Kết quả thực tế | Trạng thái |
|---|---|---|---|---|---|---|
| TC-RC4-01 | `wikipediaKeyPlaintext` | Kiểm tra vector Wikipedia thứ nhất | Key: `Key`; Plaintext: `Plaintext` | Ciphertext: `bbf316e8d940af0ad3` | Ciphertext khớp vector mong đợi | PASS |
| TC-RC4-02 | `wikipediaWikiPedia` | Kiểm tra vector Wikipedia thứ hai | Key: `Wiki`; Plaintext: `pedia` | Ciphertext: `1021bf0420` | Ciphertext khớp vector mong đợi | PASS |
| TC-RC4-03 | `wikipediaSecretAttackAtDawn` | Kiểm tra vector Wikipedia thứ ba | Key: `Secret`; Plaintext: `Attack at dawn` | Ciphertext: `45a01f645fc35b383552544b9bf5` | Ciphertext khớp vector mong đợi | PASS |
| TC-RC4-04 | `rfc6229Key40bit` | Đối chiếu keystream theo RFC 6229 với khóa 40 bit | Key (hex): `01 02 03 04 05`; offset 0; lấy 16 byte | `b2396305f03dc027ccc3524a0a1118a8` | Keystream khớp vector RFC 6229 | PASS |
| TC-RC4-05 | `rfc6229Key64bit` | Đối chiếu keystream theo RFC 6229 với khóa 64 bit | Key (hex): `01 02 03 04 05 06 07 08`; offset 0; lấy 16 byte | `97ab8a1bf0afb96132f2f67258da15a8` | Keystream khớp vector RFC 6229 | PASS |
| TC-RC4-06 | `rfc6229Key128bit` | Đối chiếu keystream theo RFC 6229 với khóa 128 bit | Key (hex): `01 02 03 04 05 06 07 08 09 0A 0B 0C 0D 0E 0F 10`; offset 0; lấy 16 byte | `9ac7cc9a609d1ef7b2932899cde41b97` | Keystream khớp vector RFC 6229 | PASS |
| TC-RC4-07 | `decryptRestoresPlaintext` | Kiểm tra giải mã khôi phục bản rõ | Mã hóa dữ liệu hợp lệ rồi giải mã bằng cùng khóa | Bản rõ sau giải mã giống dữ liệu ban đầu | Test xác nhận bản rõ được khôi phục | PASS |
| TC-RC4-08 | `keystreamContinuesAcrossCalls` | Kiểm tra tiếp tục keystream qua nhiều lần gọi | Sinh keystream qua các lần gọi liên tiếp trên cùng trạng thái | Keystream tiếp tục đúng trạng thái | Test xác nhận keystream tiếp tục chính xác | PASS |
| TC-RC4-09 | `resetRestartsKeystream` | Kiểm tra reset khởi động lại keystream | Sinh keystream, reset rồi sinh lại với cùng khóa | Keystream sau reset giống keystream ban đầu | Test xác nhận keystream được khởi động lại | PASS |
| TC-RC4-10 | `emptyDataGivesEmptyOutput` | Kiểm tra dữ liệu đầu vào rỗng | Dữ liệu đầu vào là mảng byte rỗng | Trả về mảng kết quả rỗng | Test xác nhận kết quả rỗng | PASS |
| TC-RC4-11 | `keyIsCopiedNotShared` | Kiểm tra khóa đầu vào được sao chép | Khởi tạo bằng mảng khóa, sau đó thay đổi mảng bên ngoài | Khóa nội bộ không bị thay đổi | Test xác nhận khóa nội bộ độc lập | PASS |
| TC-RC4-12 | `invalidKeyIsRejected` | Kiểm tra từ chối khóa không hợp lệ | Khóa null, khóa rỗng và khóa dài 257 byte | Từ chối các khóa không hợp lệ | Test xác nhận các khóa không hợp lệ bị từ chối | PASS |
| TC-RC4-13 | `keyOf256BytesIsAccepted` | Kiểm tra chấp nhận khóa dài 256 byte | Khóa có độ dài 256 byte | Khởi tạo thuật toán thành công | Test xác nhận khóa 256 byte được chấp nhận | PASS |
| TC-RC4-14 | `nullDataIsRejected` | Kiểm tra từ chối dữ liệu null | Dữ liệu đầu vào: `null` | Phát sinh ngoại lệ phù hợp | Test xác nhận dữ liệu null bị từ chối | PASS |
| TC-RC4-15 | `negativeKeystreamLengthIsRejected` | Kiểm tra từ chối độ dài keystream âm | Độ dài yêu cầu: `-1` | Phát sinh ngoại lệ phù hợp | Test xác nhận độ dài âm bị từ chối | PASS |
| TC-RC4-16 | `invalidHexIsRejected` | Kiểm tra từ chối chuỗi Hex không hợp lệ | Chuỗi Hex sai định dạng như `abc`, `zz` và null | Từ chối dữ liệu Hex không hợp lệ | Test xác nhận dữ liệu Hex sai bị từ chối | PASS |
| TC-RC4-17 | `hexRoundTrip` | Kiểm tra chuyển đổi Hex hai chiều | Chuyển byte sang Hex rồi chuyển ngược lại | Dữ liệu byte sau chuyển đổi giống dữ liệu ban đầu | Test xác nhận dữ liệu được khôi phục | PASS |
| TC-RC4-18 | `listenerReceivesAllSteps` | Kiểm tra listener nhận các bước xử lý | Đăng ký listener và thực hiện thuật toán | Listener nhận được các bước xử lý | Test xác nhận listener nhận callback | PASS |
| TC-RC4-19 | `traceOffMeansNoCallbacks` | Kiểm tra không callback khi trace tắt | Tắt trace và thực hiện thuật toán với listener | Listener không nhận callback trace | Test xác nhận không có callback trace | PASS |
| TC-RC4-20 | `listenerReportsCorrectKeystreamByte` | Kiểm tra byte keystream listener báo cáo | Thực hiện thuật toán và kiểm tra byte được listener báo | Byte listener báo trùng byte keystream thực tế | Test xác nhận byte được báo cáo chính xác | PASS |
| TC-RC4-21 | `changingStateCopyDoesNotAffectAlgorithm` | Kiểm tra thay đổi bản sao trạng thái | Lấy bản sao trạng thái rồi thay đổi bản sao | Trạng thái thuật toán không bị thay đổi | Test xác nhận trạng thái nội bộ không đổi | PASS |
| TC-RC4-22 | `getStateCopyIsACopy` | Kiểm tra getter trả về bản sao trạng thái | Gọi hàm lấy trạng thái và kiểm tra tính độc lập của mảng trả về | Mảng trả về độc lập với trạng thái nội bộ | Test xác nhận getter trả về bản sao | PASS |

## 3. ReuseDemo – ReuseDemoTest

Tổng số: **20 test case**.

| Mã TC | Mục tiêu kiểm thử | Dữ liệu đầu vào / Điều kiện | Kết quả mong đợi | Kết quả thực tế | Trạng thái |
|---|---|---|---|---|---|
| TC-REUSE-01 | XOR hai mảng byte | A = [0F, 55], B = [33, 0F] | Kết quả [3C, 5A] | Test chạy thành công; kết quả khớp mong đợi | PASS |
| TC-REUSE-02 | XOR mảng với chính nó | [12, 34, 56] XOR chính nó | Mảng kết quả [00, 00, 00] | Test chạy thành công; kết quả khớp mong đợi | PASS |
| TC-REUSE-03 | XOR hai mảng khác độ dài | Mảng [1, 2] và [3] | Ném `IllegalArgumentException` | Test xác nhận trường hợp đầu vào không hợp lệ | PASS |
| TC-REUSE-04 | XOR dữ liệu null | Một trong hai mảng là null | Ném `IllegalArgumentException` | Test xác nhận trường hợp đầu vào null | PASS |
| TC-REUSE-05 | Kiểm tra bản mã mẫu | HELLO với keystream [12, 34, 56, 78, 9A] | Bản mã [5A, 71, 1A, 34, D5] | Bản mã trong demo: [5A, 71, 1A, 34, D5] | PASS |
| TC-REUSE-06 | Mã hóa và giải mã bằng XOR | Mã hóa HELLO rồi XOR lần nữa với cùng keystream | Khôi phục đúng HELLO ban đầu | Test xác nhận khôi phục đúng bản rõ | PASS |
| TC-REUSE-07 | Keystream dài hơn bản rõ | Plaintext [10, 20], key [01, 02, 03] | Kết quả [11, 22] | Test chạy thành công; kết quả khớp mong đợi | PASS |
| TC-REUSE-08 | Keystream quá ngắn | HELLO với keystream chỉ có 2 byte | Ném `IllegalArgumentException` | Test xác nhận trường hợp keystream không đủ dài | PASS |
| TC-REUSE-09 | Mã hóa dữ liệu null | Plaintext hoặc keystream là null | Ném `IllegalArgumentException` | Test xác nhận dữ liệu null bị từ chối | PASS |
| TC-REUSE-10 | Kiểm tra tính chất tái sử dụng keystream | Mã hóa HELLO và WORLD bằng cùng keystream | C1 XOR C2 = P1 XOR P2 | Trong demo: hai vế đều là `1F 0A 1E 00 0B` | PASS |
| TC-REUSE-11 | Hai bản mã khác độ dài | C1 = [12, 34, 56], C2 = [01, 02] | So sánh phần chung, kết quả [13, 36] | Test chạy thành công; phần chung được xử lý | PASS |
| TC-REUSE-12 | Khôi phục một phần bản rõ | Biết trước HEL của bản rõ thứ nhất | Khôi phục được WOR của bản rõ thứ hai | Trong demo: khôi phục được `WOR` | PASS |
| TC-REUSE-13 | Bản rõ đã biết vượt độ dài chung | Hai mảng dài 2 byte, dữ liệu đã biết dài 3 byte | Ném `IllegalArgumentException` | Test xác nhận độ dài vượt giới hạn bị từ chối | PASS |
| TC-REUSE-14 | Kiểm tra dữ liệu rỗng | Các mảng byte có độ dài 0 | Các phép xử lý trả về mảng rỗng | Test chạy thành công; kết quả rỗng | PASS |
| TC-REUSE-15 | Chuyển byte sang Hex | [00, 0F, FF] | Chuỗi `00 0F FF` | Test chạy thành công; chuỗi Hex đúng định dạng | PASS |
| TC-REUSE-16 | Chạy kịch bản mặc định | Gọi `runDemo()` | Không phát sinh ngoại lệ | Log demo mặc định được in ra, không phát sinh lỗi | PASS |
| TC-REUSE-17 | Chạy kịch bản tùy chỉnh khác độ dài | CAT, HOUSE, keystream mẫu, độ dài đã biết 2 | Không phát sinh ngoại lệ | Log demo tùy chỉnh được in ra, không phát sinh lỗi | PASS |
| TC-REUSE-18 | Độ dài bản rõ đã biết âm | `knownLength = -1` | Ném `IllegalArgumentException` | Test xác nhận giá trị âm bị từ chối | PASS |
| TC-REUSE-19 | Độ dài bản rõ đã biết vượt giới hạn | Hai bản rõ dài 3 ký tự, `knownLength = 4` | Ném `IllegalArgumentException` | Test xác nhận giá trị vượt giới hạn bị từ chối | PASS |
| TC-REUSE-20 | Dữ liệu đầu vào null | Một trong plaintext, plaintext thứ hai hoặc keystream là null | Ném `IllegalArgumentException` | Test xác nhận dữ liệu null bị từ chối | PASS |

## 4. Kết quả chạy kiểm thử – lần chạy ngày 30/11/2026

| Lớp kiểm thử | Số test | Failures | Errors | Skipped |
|---|---:|---:|---:|---:|
| `A51Test` | 20 | 0 | 0 | 0 |
| `RC4Test` | 22 | 0 | 0 | 0 |
| `ReuseDemoTest` | 20 | 0 | 0 | 0 |
| **Tổng cộng** | **62** | **0** | **0** | **0** |

- Kết quả Maven: **BUILD SUCCESS**
- Tổng thời gian chạy: **3.346 giây**
- Thời điểm kết thúc theo log: `2026-11-30T21:17:05+07:00`

**Lưu ý:** Log Maven xác nhận số lượng test và trạng thái thành công theo từng lớp. Các cột kết quả thực tế trong bảng mô tả kết quả/assertion tương ứng của test; log tổng hợp không in riêng kết quả từng method.
