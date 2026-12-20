
package vn.edu.dt02;

import vn.edu.dt02.cipher.A51;
import vn.edu.dt02.cipher.A51Trace;
import vn.edu.dt02.cipher.RC4;
import vn.edu.dt02.cipher.RC4Trace;
import vn.edu.dt02.service.ReuseDemo;

import java.nio.charset.StandardCharsets;
import java.util.Scanner;

/**
 * Diem vao chuong trinh mo phong A5/1, RC4 va keystream reuse.
 * Main chi dieu phoi, khong cai dat lai thuat toan.
 */
public class Main {

    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("   MO PHONG MAT MA DONG A5/1 VA RC4");
        System.out.println("==========================================");

        boolean running = true;

        while (running) {
            System.out.println("\n========== MENU CHINH ==========");
            System.out.println("1. Mo phong A5/1");
            System.out.println("2. Mo phong RC4");
            System.out.println("3. Demo dung lai keystream");
            System.out.println("0. Thoat");

            int choice = readInt("Lua chon: ");

            switch (choice) {
                case 1 -> a51Menu();
                case 2 -> rc4Menu();
                case 3 -> runReuseDemo();
                case 0 -> {
                    running = false;
                    System.out.println("Da thoat chuong trinh.");
                }
                default ->
                        System.out.println("Lua chon khong hop le. Vui long chon lai.");
            }
        }
    }

    // ================= MENU A5/1 =================

    private static void a51Menu() {
        boolean back = false;

        while (!back) {
            System.out.println("\n========== MENU A5/1 ==========");
            System.out.println("1. Sinh keystream");
            System.out.println("2. Ma hoa van ban");
            System.out.println("3. Giai ma tu HEX");
            System.out.println("4. Xem qua trinh tung buoc (Trace)");
            System.out.println("0. Quay lai menu chinh");

            int choice = readInt("Lua chon: ");

            try {
                switch (choice) {
                    case 1 -> a51Generate();
                    case 2 -> a51Encrypt();
                    case 3 -> a51Decrypt();
                    case 4 -> a51Trace();
                    case 0 -> back = true;
                    default ->
                            System.out.println("Lua chon khong hop le.");
                }
            } catch (IllegalArgumentException ex) {
                System.out.println("Du lieu khong hop le: " + ex.getMessage());
            } catch (Exception ex) {
                System.out.println("Co loi khi thuc hien A5/1: " + ex.getMessage());
            }
        }
    }

    private static void a51Generate() {
        byte[] key = readA51Key();
        int length = readNonNegativeInt("Do dai keystream (byte): ");

        A51 a51 = new A51(key);
        byte[] stream = a51.generateKeystream(length);

        System.out.println("Keystream (HEX): " + RC4.toHex(stream));
    }

    private static void a51Encrypt() {
        byte[] key = readA51Key();
        String plaintext = readLine("Nhap van ban can ma hoa: ");

        byte[] ciphertext = new A51(key).encrypt(
                plaintext.getBytes(StandardCharsets.UTF_8)
        );

        System.out.println("Ban ro (UTF-8): " + plaintext);
        System.out.println("Ban ma (HEX): " + RC4.toHex(ciphertext));
    }

    private static void a51Decrypt() {
        byte[] key = readA51Key();
        byte[] ciphertext = readHexBytes("Nhap ban ma HEX: ");

        byte[] plaintext = new A51(key).decrypt(ciphertext);

        System.out.println(
                "Ban ro (UTF-8): " +
                        new String(plaintext, StandardCharsets.UTF_8)
        );
        System.out.println("Ban ro (HEX): " + RC4.toHex(plaintext));
    }

    private static void a51Trace() {
        byte[] key = readA51Key();
        int length = readNonNegativeInt("So byte keystream can sinh: ");

        A51 a51 = new A51(key);
        a51.enableTrace();

        byte[] stream = a51.generateKeystream(length);

        A51Trace.print(a51);

        System.out.println("Keystream (HEX): " + RC4.toHex(stream));
    }

    // ================= MENU RC4 =================

    private static void rc4Menu() {
        boolean back = false;

        while (!back) {
            System.out.println("\n========== MENU RC4 ==========");
            System.out.println("1. Sinh keystream");
            System.out.println("2. Ma hoa van ban");
            System.out.println("3. Giai ma tu HEX");
            System.out.println("4. Xem qua trinh tung buoc (KSA/PRGA)");
            System.out.println("0. Quay lai menu chinh");

            int choice = readInt("Lua chon: ");

            try {
                switch (choice) {
                    case 1 -> rc4Generate();
                    case 2 -> rc4Encrypt();
                    case 3 -> rc4Decrypt();
                    case 4 -> rc4Trace();
                    case 0 -> back = true;
                    default ->
                            System.out.println("Lua chon khong hop le.");
                }
            } catch (IllegalArgumentException ex) {
                System.out.println("Du lieu khong hop le: " + ex.getMessage());
            } catch (Exception ex) {
                System.out.println("Co loi khi thuc hien RC4: " + ex.getMessage());
            }
        }
    }

    private static void rc4Generate() {
        byte[] key = readRc4Key();
        int length = readNonNegativeInt("Do dai keystream (byte): ");

        RC4 rc4 = new RC4(key);
        byte[] stream = rc4.generateKeystream(length);

        System.out.println("Keystream (HEX): " + RC4.toHex(stream));
    }

    private static void rc4Encrypt() {
        byte[] key = readRc4Key();
        String plaintext = readLine("Nhap van ban can ma hoa: ");

        byte[] ciphertext = new RC4(key).encrypt(
                plaintext.getBytes(StandardCharsets.UTF_8)
        );

        System.out.println("Ban ro (UTF-8): " + plaintext);
        System.out.println("Ban ma (HEX): " + RC4.toHex(ciphertext));
    }

    private static void rc4Decrypt() {
        byte[] key = readRc4Key();
        byte[] ciphertext = readHexBytes("Nhap ban ma HEX: ");

        byte[] plaintext = new RC4(key).decrypt(ciphertext);

        System.out.println(
                "Ban ro (UTF-8): " +
                        new String(plaintext, StandardCharsets.UTF_8)
        );
        System.out.println("Ban ro (HEX): " + RC4.toHex(plaintext));
    }

    private static void rc4Trace() {
        byte[] key = readRc4Key();
        int length = readNonNegativeInt("So byte keystream can sinh: ");

        RC4 rc4 = new RC4(key, new RC4Trace());
        byte[] stream = rc4.generateKeystream(length);

        System.out.println("Keystream (HEX): " + RC4.toHex(stream));
    }

    // ================= REUSE DEMO =================

    private static void runReuseDemo() {
        System.out.println(
                "\nChay kich ban demo dung lai keystream voi du lieu gia lap..."
        );

        ReuseDemo.runDemo();
    }

    // ================= NHAP DU LIEU =================

    private static byte[] readA51Key() {
        byte[] key = readHexBytes(
                "Nhap khoa A5/1 (HEX, dung 8 byte = 16 ky tu hex): "
        );

        if (key.length != 8) {
            throw new IllegalArgumentException(
                    "Khoa A5/1 phai dung 8 byte (16 ky tu HEX)."
            );
        }

        return key;
    }

    // RC4 nhan khoa UTF-8, do dai tu 1 den 256 byte.
    private static byte[] readRc4Key() {
        byte[] key = readLine(
                "Nhap khoa RC4 (1-256 byte UTF-8): "
        ).getBytes(StandardCharsets.UTF_8);

        if (key.length < 1 || key.length > 256) {
            throw new IllegalArgumentException(
                    "Khoa RC4 phai dai tu 1 den 256 byte UTF-8."
            );
        }

        return key;
    }

    private static byte[] readHexBytes(String prompt) {
        return RC4.fromHex(readLine(prompt).trim());
    }

    private static int readInt(String prompt) {
        while (true) {
            String value = readLine(prompt);

            try {
                return Integer.parseInt(value.trim());
            } catch (NumberFormatException ex) {
                System.out.println("Vui long nhap mot so nguyen.");
            }
        }
    }

    private static int readNonNegativeInt(String prompt) {
        while (true) {
            int value = readInt(prompt);

            if (value >= 0) {
                return value;
            }

            System.out.println("Gia tri khong duoc am.");
        }
    }

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return SCANNER.nextLine();
    }
}
