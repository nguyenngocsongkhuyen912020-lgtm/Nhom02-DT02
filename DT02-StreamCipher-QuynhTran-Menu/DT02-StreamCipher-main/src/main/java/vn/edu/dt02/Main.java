package vn.edu.dt02;

import vn.edu.dt02.cipher.A51;
import vn.edu.dt02.cipher.A51TraceStep;
import vn.edu.dt02.cipher.RC4;
import vn.edu.dt02.cipher.RC4Listener;
import vn.edu.dt02.service.ReuseDemo;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Scanner;

/**
 * Điểm vào chương trình mô phỏng A5/1, RC4 và keystream reuse.
 * Main chỉ điều phối, không cài đặt lại thuật toán.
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
                default -> System.out.println("Lua chon khong hop le. Vui long chon lai.");
            }
        }
    }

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
                    default -> System.out.println("Lua chon khong hop le.");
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
        byte[] keystream = a51.generateKeystream(length);
        System.out.println("Keystream (HEX): " + toHex(keystream));
    }

    private static void a51Encrypt() {
        byte[] key = readA51Key();
        String plaintext = readLine("Nhap van ban can ma hoa: ");
        A51 a51 = new A51(key);
        byte[] ciphertext = a51.encrypt(plaintext.getBytes(StandardCharsets.UTF_8));
        System.out.println("Ban ma (HEX): " + toHex(ciphertext));
    }

    private static void a51Decrypt() {
        byte[] key = readA51Key();
        byte[] ciphertext = readHexBytes("Nhap ban ma HEX: ");
        A51 a51 = new A51(key);
        byte[] plaintext = a51.decrypt(ciphertext);
        System.out.println("Ban ro: " + new String(plaintext, StandardCharsets.UTF_8));
        System.out.println("Ban ro (HEX): " + toHex(plaintext));
    }

    private static void a51Trace() {
        byte[] key = readA51Key();
        int length = readNonNegativeInt("So byte keystream can sinh: ");
        A51 a51 = new A51(key);
        a51.enableTrace();
        byte[] keystream = a51.generateKeystream(length);

        System.out.println("\nKeystream (HEX): " + toHex(keystream));
        List<A51TraceStep> steps = a51.getTrace();
        System.out.println("\n========== A5/1 TRACE ==========");
        for (int index = 0; index < steps.size(); index++) {
            A51TraceStep step = steps.get(index);
            System.out.println("\nBuoc bit " + (index + 1));
            System.out.println("R1 truoc : " + bits(step.getBefore().getR1()));
            System.out.println("R2 truoc : " + bits(step.getBefore().getR2()));
            System.out.println("R3 truoc : " + bits(step.getBefore().getR3()));
            System.out.println("Majority : " + step.getMajorityBit());
            System.out.println("Thanh ghi duoc dich: "
                    + shiftedRegisters(step.isShiftedR1(), step.isShiftedR2(), step.isShiftedR3()));
            System.out.println("Keystream bit: " + step.getKeystreamBit());
            System.out.println("R1 sau   : " + bits(step.getAfter().getR1()));
            System.out.println("R2 sau   : " + bits(step.getAfter().getR2()));
            System.out.println("R3 sau   : " + bits(step.getAfter().getR3()));
        }
    }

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
                    default -> System.out.println("Lua chon khong hop le.");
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
        System.out.println("Keystream (HEX): " + RC4.toHex(rc4.generateKeystream(length)));
    }

    private static void rc4Encrypt() {
        byte[] key = readRc4Key();
        String plaintext = readLine("Nhap van ban can ma hoa: ");
        RC4 rc4 = new RC4(key);
        byte[] ciphertext = rc4.encrypt(plaintext.getBytes(StandardCharsets.UTF_8));
        System.out.println("Ban ma (HEX): " + RC4.toHex(ciphertext));
    }

    private static void rc4Decrypt() {
        byte[] key = readRc4Key();
        byte[] ciphertext = readHexBytes("Nhap ban ma HEX: ");
        RC4 rc4 = new RC4(key);
        byte[] plaintext = rc4.decrypt(ciphertext);
        System.out.println("Ban ro: " + new String(plaintext, StandardCharsets.UTF_8));
        System.out.println("Ban ro (HEX): " + RC4.toHex(plaintext));
    }

    private static void rc4Trace() {
        byte[] key = readRc4Key();
        int length = readNonNegativeInt("So byte keystream can sinh: ");

        RC4Listener listener = new RC4Listener() {
            @Override
            public void onKsaStart(byte[] keyCopy) {
                System.out.println("\n[KSA] Bat dau voi khoa: " + RC4.toHex(keyCopy));
            }

            @Override
            public void onKsaStep(int i, int j, int[] sCopy) {
                System.out.printf("[KSA] Buoc %3d: j=%3d, swap(S[%d], S[%d])%n",
                        i + 1, j, i, j);
            }

            @Override
            public void onKsaEnd(int[] sCopy) {
                System.out.println("[KSA] Hoan tat. Trang thai S (256 gia tri) da duoc tao.");
            }

            @Override
            public void onPrgaStep(long n, int i, int j, int t, int k, int[] sCopy) {
                System.out.printf("[PRGA] Byte %d: i=%d, j=%d, t=%d, K=%02X%n",
                        n, i, j, t, k);
            }
        };

        RC4 rc4 = new RC4(key, listener);
        byte[] keystream = rc4.generateKeystream(length);
        System.out.println("Keystream (HEX): " + RC4.toHex(keystream));
    }

    private static void runReuseDemo() {
        System.out.println("\nChay kich ban demo dung lai keystream voi du lieu gia lap...");
        ReuseDemo.runDemo();
    }

    private static byte[] readA51Key() {
        byte[] key = readHexBytes("Nhap khoa A5/1 (HEX, dung 8 byte = 16 ky tu hex): ");
        if (key.length != 8) {
            throw new IllegalArgumentException("Khoa A5/1 phai dung 8 byte (16 ky tu HEX).");
        }
        return key;
    }

    private static byte[] readRc4Key() {
        byte[] key = readHexBytes("Nhap khoa RC4 (HEX, tu 1 den 256 byte): ");
        if (key.length < 1 || key.length > 256) {
            throw new IllegalArgumentException("Khoa RC4 phai dai tu 1 den 256 byte.");
        }
        return key;
    }

    private static byte[] readHexBytes(String prompt) {
        String value = readLine(prompt);
        return RC4.fromHex(value);
    }

    private static int readInt(String prompt) {
        while (true) {
            String value = readLine(prompt);
            try {
                return Integer.parseInt(value);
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
        return SCANNER.nextLine().trim();
    }

    private static String toHex(byte[] data) {
        return RC4.toHex(data);
    }

    private static String bits(int[] values) {
        StringBuilder result = new StringBuilder(values.length);
        for (int value : values) {
            result.append(value);
        }
        return result.toString();
    }

    private static String shiftedRegisters(boolean r1, boolean r2, boolean r3) {
        StringBuilder result = new StringBuilder();
        if (r1) result.append("R1 ");
        if (r2) result.append("R2 ");
        if (r3) result.append("R3 ");
        return result.isEmpty() ? "Khong co" : result.toString().trim();
    }
}
