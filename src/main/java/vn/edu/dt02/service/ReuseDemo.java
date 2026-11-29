
package vn.edu.dt02.service;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HexFormat;

public class ReuseDemo {

    // 1. XOR hai mang byte cung do dai
    public static byte[] xor(byte[] a, byte[] b) {
        if (a == null || b == null) {
            throw new IllegalArgumentException(
                    "Input must not be null");
        }

        if (a.length != b.length) {
            throw new IllegalArgumentException(
                    "Arrays must have equal lengths");
        }

        byte[] result = new byte[a.length];

        for (int i = 0; i < a.length; i++) {
            result[i] = (byte) (a[i] ^ b[i]);
        }

        return result;
    }

    // 2. Ma hoa ban ro bang keystream
    public static byte[] encrypt(byte[] plaintext,
                                 byte[] keystream) {
        if (plaintext == null || keystream == null) {
            throw new IllegalArgumentException(
                    "Input must not be null");
        }

        if (keystream.length < plaintext.length) {
            throw new IllegalArgumentException(
                    "Keystream is too short");
        }

        byte[] keyPart = Arrays.copyOf(
                keystream, plaintext.length);

        return xor(plaintext, keyPart);
    }

    // 3. XOR hai ban ma tren phan do dai chung
    public static byte[] compareCiphertexts(byte[] c1,
                                            byte[] c2) {
        if (c1 == null || c2 == null) {
            throw new IllegalArgumentException(
                    "Ciphertexts must not be null");
        }

        int length = Math.min(c1.length, c2.length);

        return xor(
                Arrays.copyOf(c1, length),
                Arrays.copyOf(c2, length)
        );
    }

    // 4. Khoi phuc phan dau cua P2 khi biet phan dau P1
    public static byte[] recoverPartialPlaintext(
            byte[] c1,
            byte[] c2,
            byte[] knownPlaintext) {

        if (knownPlaintext == null) {
            throw new IllegalArgumentException(
                    "Known plaintext must not be null");
        }

        byte[] cipherXor = compareCiphertexts(c1, c2);

        if (knownPlaintext.length > cipherXor.length) {
            throw new IllegalArgumentException(
                    "Known plaintext exceeds common length");
        }

        return xor(
                Arrays.copyOf(
                        cipherXor, knownPlaintext.length),
                knownPlaintext
        );
    }

    // 5. Chuyen mang byte sang chuoi Hex
    public static String toHex(byte[] data) {
        return HexFormat.ofDelimiter(" ")
                .withUpperCase()
                .formatHex(data);
    }


    // 6.1. Chay kich ban mac dinh
    public static void runDemo() {
        byte[] keystream = {
                0x12, 0x34, 0x56, 0x78, (byte) 0x9A
        };

        runDemo("HELLO", "WORLD", keystream, 3);
    }

    // 6.2. Chay kich ban voi du lieu tuy chinh
    public static void runDemo(
            String plaintext1,
            String plaintext2,
            byte[] keystream,
            int knownLength) {

        if (plaintext1 == null || plaintext2 == null
                || keystream == null) {
            throw new IllegalArgumentException(
                    "Input must not be null");
        }

        byte[] p1 = plaintext1.getBytes(
                StandardCharsets.UTF_8);

        byte[] p2 = plaintext2.getBytes(
                StandardCharsets.UTF_8);

        int commonLength = Math.min(p1.length, p2.length);

        if (knownLength < 0 || knownLength > commonLength) {
            throw new IllegalArgumentException(
                    "Invalid known plaintext length");
        }

        byte[] c1 = encrypt(p1, keystream);
        byte[] c2 = encrypt(p2, keystream);

        byte[] cipherXor = compareCiphertexts(c1, c2);
        byte[] plainXor = compareCiphertexts(p1, p2);

        System.out.println(
                "========== KEYSTREAM REUSE DEMO ==========");

        System.out.println(
                "Synthetic data - Educational use only");

        System.out.println("\n[1] INPUT DATA");

        System.out.println("P1: " + plaintext1);
        System.out.println("P1 (Hex): " + toHex(p1));

        System.out.println("P2: " + plaintext2);
        System.out.println("P2 (Hex): " + toHex(p2));

        System.out.println(
                "Shared keystream: " + toHex(keystream));

        System.out.println("\n[2] ENCRYPTION");

        System.out.println("C1 = P1 XOR K: " + toHex(c1));
        System.out.println("C2 = P2 XOR K: " + toHex(c2));

        System.out.println("\n[3] KEYSTREAM REUSE");

        if (c1.length != c2.length) {
            System.out.println(
                    "Different lengths: comparing common prefix");
        }

        System.out.println(
                "C1 XOR C2: " + toHex(cipherXor));

        System.out.println(
                "P1 XOR P2: " + toHex(plainXor));

        System.out.println(
                "Equal: " + Arrays.equals(cipherXor, plainXor));

        System.out.println("\n[4] PARTIAL RECOVERY");

        // Lay phan dau da biet cua P1
        byte[] knownP1 = Arrays.copyOf(p1, knownLength);

        byte[] recoveredP2 = recoverPartialPlaintext(
                c1, c2, knownP1);

        String recoveredText = new String(
                recoveredP2, StandardCharsets.UTF_8);

        System.out.println("Known P1 prefix: " +
                new String(knownP1, StandardCharsets.UTF_8));

        System.out.println(
                "Known P1 (Hex): " + toHex(knownP1));

        System.out.println(
                "Recovered P2 (Hex): " + toHex(recoveredP2));

        System.out.println(
                "Recovered P2 prefix: " + recoveredText);

        int unknownLength = p2.length - recoveredP2.length;

        System.out.println(
                "Partial P2: " + recoveredText
                        + "?".repeat(unknownLength));

        System.out.println("\n[5] LIMITATIONS");

        System.out.println(
                "Recovery requires the same aligned keystream.");

        System.out.println(
                "Only positions with known plaintext are recovered.");

        System.out.println(
                "Unknown bytes cannot be determined by XOR alone.");

        System.out.println(
                "==========================================");
    }

    // 7. Chay doc lap
    public static void main(String[] args) {
            runDemo();
    }
}