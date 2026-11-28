# Vector thử RC4 – ĐT02 (Song Khuyên)

Bản mã = bản rõ XOR keystream. Mọi giá trị hex viết thường.

## Nhóm 1 – Vector bản rõ → bản mã
Nguồn: bài viết "RC4", mục Test vectors, Wikipedia (https://en.wikipedia.org/wiki/RC4).
Kiểm tra bằng: RC4Demo.java.

| # | Khóa (ASCII) | Bản rõ (ASCII) | Bản mã mong đợi (hex) | Bản mã chương trình | Kết luận |
|---|---|---|---|---|---|
| 1 | `Key` | `Plaintext` | `bbf316e8d940af0ad3` | `bbf316e8d940af0ad3` | Khớp |
| 2 | `Wiki` | `pedia` | `1021bf0420` | `1021bf0420` | Khớp |
| 3 | `Secret` | `Attack at dawn` | `45a01f645fc35b383552544b9bf5` | `45a01f645fc35b383552544b9bf5` | Khớp |

## Nhóm 2 – Vector keystream, offset 0 (16 byte đầu)
Nguồn: RFC 6229, "Test Vectors for the Stream Cipher RC4" (https://www.rfc-editor.org/rfc/rfc6229), mục khóa 40, 64 và 128 bit.
Khóa là các byte 01 02 03 … (hex).
Kiểm tra bằng: RC4Test.java (rfc6229Key40bit, rfc6229Key64bit, rfc6229Key128bit).

| # | Khóa (hex) | Keystream mong đợi, offset 0 (hex) | Keystream chương trình | Kết luận |
|---|---|---|---|---|
| 4 | `0102030405` (40 bit) | `b2396305f03dc027ccc3524a0a1118a8` | `b2396305f03dc027ccc3524a0a1118a8` | Khớp |
| 5 | `0102030405060708` (64 bit) | `97ab8a1bf0afb96132f2f67258da15a8` | `97ab8a1bf0afb96132f2f67258da15a8` | Khớp |
| 6 | `0102030405060708090a0b0c0d0e0f10` (128 bit) | `9ac7cc9a609d1ef7b2932899cde41b97` | `9ac7cc9a609d1ef7b2932899cde41b97` | Khớp |

Kết quả chạy: RC4Demo (3/3 vector khớp), RC4Test (22/22 test đạt).