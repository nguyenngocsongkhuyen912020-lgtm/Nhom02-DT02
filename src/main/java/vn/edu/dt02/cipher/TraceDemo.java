
package vn.edu.dt02.cipher;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class TraceDemo {

    public static void main(String[] args) {

        // Hiển thị tiếng Việt đúng font UTF-8
        System.setOut(new PrintStream(
                System.out, true, StandardCharsets.UTF_8
        ));

        // ==============================
        // PHAN 1: RC4 TRACE
        // ==============================
        System.out.println("======================================");
        System.out.println("             RC4 TRACE");
        System.out.println("======================================");

        byte[] rc4Key = "Key".getBytes(StandardCharsets.US_ASCII);

        // Khởi tạo RC4 kèm bộ ghi Trace
        RC4 rc4 = new RC4(rc4Key, new RC4Trace());

        // Sinh 8 byte Keystream
        byte[] rc4Keystream = rc4.generateKeystream(8);

        System.out.println();
        System.out.println("Keystream RC4: " + RC4.toHex(rc4Keystream));

        // ==============================
        // PHAN 2: A5/1 TRACE
        // ==============================
        System.out.println();
        System.out.println("======================================");
        System.out.println("             A5/1 TRACE");
        System.out.println("======================================");

        byte[] a51Key = "12345678".getBytes(StandardCharsets.US_ASCII);

        // Khởi tạo A5/1
        A51 a51 = new A51(a51Key);

        // Bật chế độ Trace
        a51.enableTrace();

        // Sinh 2 byte Keystream = 16 bit = 16 bước Trace
        byte[] a51Keystream = a51.generateKeystream(2);

        // In toàn bộ lịch sử Trace
        A51Trace.print(a51);

        System.out.println();
        System.out.println("Keystream A5/1: " + RC4.toHex(a51Keystream));

        System.out.println();
        System.out.println("========== KET THUC TRACE ==========");
    }
}
