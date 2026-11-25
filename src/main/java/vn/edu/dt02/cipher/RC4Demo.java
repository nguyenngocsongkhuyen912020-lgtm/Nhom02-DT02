package vn.edu.dt02.cipher;
import java.nio.charset.StandardCharsets;

/** Chạy thử nhanh RC4 có hiển thị từng bước (để chụp minh chứng). Tác giả: Song Khuyên. */
public class RC4Demo {
    public static void main(String[] args) {
        byte[] key = "Key".getBytes(StandardCharsets.UTF_8);
        byte[] plain = "Plaintext".getBytes(StandardCharsets.UTF_8);
        RC4 rc4 = new RC4(key);          // KSA chạy trong constructor, nên bật trace trước rồi reset
        rc4.setTrace(true);
        rc4.reset();
        byte[] c = rc4.encrypt(plain);
        System.out.println("Bản mã   : " + RC4.toHex(c));
        System.out.println("Kỳ vọng  : bbf316e8d940af0ad3");
        System.out.println("Kết luận : " + (RC4.toHex(c).equals("bbf316e8d940af0ad3") ? "KHỚP" : "KHÔNG KHỚP"));
        rc4.setTrace(false);
        rc4.reset();
        System.out.println("Giải mã  : " + new String(rc4.decrypt(c), StandardCharsets.UTF_8));
    }
}

