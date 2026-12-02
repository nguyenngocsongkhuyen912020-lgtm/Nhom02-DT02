package vn.edu.dt02.cipher;

import java.nio.charset.StandardCharsets;

/**
 * Chạy thử RC4: (1) in bảng đối chiếu với vector thử chuẩn, (2) chạy mẫu có hiển thị từng bước
 * để chụp minh chứng. Tác giả: Song Khuyên.
 *
 * Phần (2) dùng một listener in tạm cho gọn; khi tích hợp, RC4Trace của Thúy Hằng sẽ thay thế.
 */
public class RC4Demo {

    /** Vector thử: khóa, bản rõ (ASCII) và bản mã mong đợi (hex). Nguồn: bài "RC4" trên Wikipedia. */
    private static final String[][] VECTORS = {
            {"Key", "Plaintext", "bbf316e8d940af0ad3"},
            {"Wiki", "pedia", "1021bf0420"},
            {"Secret", "Attack at dawn", "45a01f645fc35b383552544b9bf5"},
    };

    public static void main(String[] args) {
        compareVectors();
        System.out.println();
        traceDemo();
    }

    private static void compareVectors() {
        System.out.println("=== BẢNG ĐỐI CHIẾU VECTOR THỬ RC4 ===");
        for (String[] v : VECTORS) {
            byte[] key = v[0].getBytes(StandardCharsets.US_ASCII);
            byte[] plain = v[1].getBytes(StandardCharsets.US_ASCII);
            String actual = RC4.toHex(RC4.crypt(key, plain));
            boolean ok = actual.equals(v[2]);
            System.out.println("Khóa     : " + v[0]);
            System.out.println("Bản rõ   : " + v[1]);
            System.out.println("Kỳ vọng  : " + v[2]);
            System.out.println("Chương trình: " + actual);
            System.out.println("Kết luận : " + (ok ? "KHỚP" : "KHÔNG KHỚP"));
            System.out.println("---");
        }
    }

    private static void traceDemo() {
        System.out.println("=== RC4 TỪNG BƯỚC (khóa \"Key\", bản rõ \"Plaintext\") ===");
        RC4Listener printer = new RC4Listener() {
            @Override
            public void onKsaStart(byte[] key) {
                System.out.println("KSA bắt đầu, khóa = " + RC4.toHex(key));
            }

            @Override
            public void onKsaStep(int i, int j, int[] sCopy) {
                if (i < 8) { // chỉ in vài bước đầu cho gọn
                    System.out.printf("KSA i=%3d j=%3d  hoán đổi S[%d]<->S[%d]%n", i, j, i, j);
                }
            }

            @Override
            public void onKsaEnd(int[] sCopy) {
                System.out.println("... KSA xong 256 bước. S[0..7] = " + first8(sCopy));
            }

            @Override
            public void onPrgaStep(long n, int i, int j, int t, int k, int[] sCopy) {
                System.out.printf("PRGA #%d: i=%d j=%d t=%d K=%02x%n", n, i, j, t, k);
            }

            private String first8(int[] s) {
                StringBuilder sb = new StringBuilder();
                for (int x = 0; x < 8; x++) {
                    sb.append(String.format("%02x ", s[x]));
                }
                return sb.toString().trim();
            }
        };

        byte[] key = "Key".getBytes(StandardCharsets.US_ASCII);
        byte[] plain = "Plaintext".getBytes(StandardCharsets.US_ASCII);
        RC4 rc4 = new RC4(key, printer);   // truyền listener nên KSA cũng được ghi lại
        byte[] c = rc4.encrypt(plain);
        System.out.println("Bản mã   : " + RC4.toHex(c));

        rc4.setTrace(false);
        rc4.reset();
        System.out.println("Giải mã  : " + new String(rc4.decrypt(c), StandardCharsets.US_ASCII));
    }
}
