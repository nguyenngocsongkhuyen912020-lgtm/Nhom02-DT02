
package vn.edu.dt02.cipher;

import java.util.ArrayList;
import java.util.List;

public class A51 {

    // Ba thanh ghi của A5/1
    private int[] r1;
    private int[] r2;
    private int[] r3;

    // Lưu lịch sử các bước chạy Trace
    private final List<A51TraceStep> trace = new ArrayList<>();
    private boolean traceEnabled = false;

    /**
     * Khởi tạo A5/1 với khóa đầu vào.
     */
    public A51(byte[] key) {
        if (key == null || key.length != 8) {
            throw new IllegalArgumentException("Key must be exactly 8 bytes.");
        }

        r1 = new int[19];
        r2 = new int[22];
        r3 = new int[23];

        initializeRegisters(key);
        warmUp();
    }

    private void initializeRegisters(byte[] key) {
        for (int i = 0; i < 64; i++) {
            int bit = (key[i / 8] >> (7 - (i % 8))) & 1;

            clockR1WithBit(bit);
            clockR2WithBit(bit);
            clockR3WithBit(bit);
        }
    }

    private void clockR1WithBit(int bit) {
        int feedback = r1[13] ^ r1[16] ^ r1[17] ^ r1[18] ^ bit;

        for (int i = r1.length - 1; i > 0; i--) {
            r1[i] = r1[i - 1];
        }

        r1[0] = feedback;
    }

    private void clockR2WithBit(int bit) {
        int feedback = r2[20] ^ r2[21] ^ bit;

        for (int i = r2.length - 1; i > 0; i--) {
            r2[i] = r2[i - 1];
        }

        r2[0] = feedback;
    }

    private void clockR3WithBit(int bit) {
        int feedback = r3[7] ^ r3[20] ^ r3[21] ^ r3[22] ^ bit;

        for (int i = r3.length - 1; i > 0; i--) {
            r3[i] = r3[i - 1];
        }

        r3[0] = feedback;
    }

    private void warmUp() {
        for (int i = 0; i < 64; i++) {
            clockRegisters();
        }
    }

    /**
     * Tạo một bit keystream và lưu Trace nếu được bật.
     */
    private int generateKeystreamBit() {

        // Lưu trạng thái trước khi chạy nếu Trace được bật
        A51State before = traceEnabled ? getCurrentState() : null;

        // Tính bit Majority
        int majorityBit = majority();

        // Xác định thanh ghi nào được dịch
        boolean shiftedR1 = (r1[8] == majorityBit);
        boolean shiftedR2 = (r2[10] == majorityBit);
        boolean shiftedR3 = (r3[10] == majorityBit);

        // Tạo bit Keystream
        int outputBit = r1[18] ^ r2[21] ^ r3[22];

        // Cập nhật ba thanh ghi
        clockRegisters();

        // Lưu thông tin Trace nếu được bật
        if (traceEnabled) {
            A51State after = getCurrentState();

            trace.add(new A51TraceStep(
                    before,
                    after,
                    majorityBit,
                    shiftedR1,
                    shiftedR2,
                    shiftedR3,
                    outputBit
            ));
        }

        return outputBit;
    }

    /**
     * Tạo chuỗi khóa (keystream) có độ dài length byte.
     */
    public byte[] generateKeystream(int length) {
        if (length < 0) {
            throw new IllegalArgumentException("Length must not be negative.");
        }

        byte[] keystream = new byte[length];

        for (int i = 0; i < length; i++) {
            int value = 0;

            for (int bit = 0; bit < 8; bit++) {
                value = (value << 1) | generateKeystreamBit();
            }

            keystream[i] = (byte) value;
        }

        return keystream;
    }

    /**
     * Mã hóa dữ liệu bằng XOR với keystream.
     */
    public byte[] encrypt(byte[] plaintext) {
        if (plaintext == null) {
            throw new IllegalArgumentException("Plaintext must not be null.");
        }

        byte[] keystream = generateKeystream(plaintext.length);
        byte[] ciphertext = new byte[plaintext.length];

        for (int i = 0; i < plaintext.length; i++) {
            ciphertext[i] = (byte) (plaintext[i] ^ keystream[i]);
        }

        return ciphertext;
    }

    /**
     * Giải mã dữ liệu bằng XOR với keystream.
     */
    public byte[] decrypt(byte[] ciphertext) {
        if (ciphertext == null) {
            throw new IllegalArgumentException("Ciphertext must not be null.");
        }

        byte[] keystream = generateKeystream(ciphertext.length);
        byte[] plaintext = new byte[ciphertext.length];

        for (int i = 0; i < ciphertext.length; i++) {
            plaintext[i] = (byte) (ciphertext[i] ^ keystream[i]);
        }

        return plaintext;
    }

    /**
     * Lấy trạng thái hiện tại của ba thanh ghi.
     */
    public A51State getCurrentState() {
        return new A51State(r1, r2, r3);
    }

    /**
     * Tính bit Majority từ ba thanh ghi.
     */
    private int majority() {
        int bit1 = r1[8];
        int bit2 = r2[10];
        int bit3 = r3[10];

        return (bit1 + bit2 + bit3 >= 2) ? 1 : 0;
    }

    /**
     * Cập nhật trạng thái ba thanh ghi theo quy tắc A5/1.
     */
    private void clockRegisters() {
        int majorityBit = majority();

        if (r1[8] == majorityBit) {
            shiftR1();
        }

        if (r2[10] == majorityBit) {
            shiftR2();
        }

        if (r3[10] == majorityBit) {
            shiftR3();
        }
    }

    private void shiftR1() {
        int feedback = r1[13] ^ r1[16] ^ r1[17] ^ r1[18];

        for (int i = r1.length - 1; i > 0; i--) {
            r1[i] = r1[i - 1];
        }

        r1[0] = feedback;
    }

    private void shiftR2() {
        int feedback = r2[20] ^ r2[21];

        for (int i = r2.length - 1; i > 0; i--) {
            r2[i] = r2[i - 1];
        }

        r2[0] = feedback;
    }

    private void shiftR3() {
        int feedback = r3[7] ^ r3[20] ^ r3[21] ^ r3[22];

        for (int i = r3.length - 1; i > 0; i--) {
            r3[i] = r3[i - 1];
        }

        r3[0] = feedback;
    }

    // Bật chế độ ghi Trace
    public void enableTrace() {
        trace.clear();
        traceEnabled = true;
    }

    // Tắt chế độ ghi Trace
    public void disableTrace() {
        traceEnabled = false;
    }

    // Lấy danh sách các bước Trace
    public List<A51TraceStep> getTrace() {
        return new ArrayList<>(trace);
    }
}
