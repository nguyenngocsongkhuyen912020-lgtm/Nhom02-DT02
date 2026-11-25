package vn.edu.dt02.cipher;


import java.io.PrintStream;
import java.util.Arrays;

/**
 * Mô phỏng mật mã dòng RC4 (KSA + PRGA) cho mục đích học tập, ĐT02.
 * Tác giả: Song Khuyên.
 *
 * Lưu ý: RC4 đã lỗi thời, chỉ dùng với khóa thử nghiệm và dữ liệu giả lập.
 *
 * Đối tượng RC4 có trạng thái: mỗi lần sinh keystream/mã hóa sẽ tiếp tục từ vị trí
 * hiện tại của PRGA. Muốn bắt đầu lại từ đầu keystream, gọi {@link #reset()}
 * hoặc dùng {@link #crypt(byte[], byte[])}.
 */
public class RC4 {

    private static final int N = 256;
    private static final int MAX_TRACE_KSA_LINES = 16;

    private final byte[] key;
    private final int[] s = new int[N];
    private int i;
    private int j;
    private long produced;

    private boolean trace;
    private PrintStream out = System.out;

    /** Khởi tạo RC4 với khóa 1..256 byte; chạy KSA ngay. */
    public RC4(byte[] key) {
        if (key == null || key.length == 0 || key.length > N) {
            throw new IllegalArgumentException("Khóa RC4 phải dài từ 1 đến 256 byte");
        }
        this.key = Arrays.copyOf(key, key.length);
        ksa();
    }

    /** Bật/tắt chế độ hiển thị từng bước (KSA và PRGA). Áp dụng cho các thao tác sau đó. */
    public void setTrace(boolean enabled) {
        this.trace = enabled;
    }

    public boolean isTrace() {
        return trace;
    }

    /** Đổi luồng in log (mặc định System.out), tiện cho test và chụp minh chứng. */
    public void setTraceOutput(PrintStream stream) {
        this.out = stream == null ? System.out : stream;
    }

    /** Chạy lại KSA với cùng khóa, đưa keystream về vị trí ban đầu. */
    public void reset() {
        ksa();
    }

    /** KSA: khởi tạo S = 0..255 rồi xáo trộn theo khóa. */
    private void ksa() {
        for (int k = 0; k < N; k++) {
            s[k] = k;
        }
        if (trace) {
            out.println("=== KSA: khóa = " + toHex(key) + " (" + key.length + " byte) ===");
        }
        int jj = 0;
        for (int k = 0; k < N; k++) {
            jj = (jj + s[k] + (key[k % key.length] & 0xFF)) % N;
            swap(k, jj);
            if (trace && k < MAX_TRACE_KSA_LINES) {
                out.printf("KSA i=%3d j=%3d  hoán đổi S[%d]<->S[%d]  (S[i]=%d, S[j]=%d)%n",
                        k, jj, k, jj, s[k], s[jj]);
            }
        }
        if (trace) {
            out.println("... (chỉ in " + MAX_TRACE_KSA_LINES + " bước đầu trong tổng " + N + " bước)");
            StringBuilder sb = new StringBuilder("S sau KSA (16 phần tử đầu): ");
            for (int k = 0; k < 16; k++) {
                sb.append(String.format("%02x ", s[k]));
            }
            out.println(sb.toString().trim());
        }
        i = 0;
        j = 0;
        produced = 0;
    }

    private void swap(int a, int b) {
        int t = s[a];
        s[a] = s[b];
        s[b] = t;
    }

    /** PRGA: sinh 1 byte keystream, cập nhật i, j, S. */
    private int nextByte() {
        i = (i + 1) % N;
        j = (j + s[i]) % N;
        swap(i, j);
        int idx = (s[i] + s[j]) % N;
        int k = s[idx];
        produced++;
        if (trace) {
            out.printf("PRGA #%d: i=%d j=%d  hoán đổi S[i]<->S[j]  t=(S[i]+S[j])%%256=%d  K=S[t]=%02x%n",
                    produced, i, j, idx, k);
        }
        return k;
    }

    /** Sinh length byte keystream tiếp theo. length >= 0. */
    public byte[] generateKeystream(int length) {
        if (length < 0) {
            throw new IllegalArgumentException("Độ dài keystream không được âm");
        }
        byte[] ks = new byte[length];
        for (int n = 0; n < length; n++) {
            ks[n] = (byte) nextByte();
        }
        return ks;
    }

    /** Mã hóa: XOR dữ liệu với keystream tiếp theo. */
    public byte[] encrypt(byte[] data) {
        if (data == null) {
            throw new IllegalArgumentException("Dữ liệu đầu vào không được null");
        }
        byte[] ks = generateKeystream(data.length);
        byte[] res = new byte[data.length];
        for (int n = 0; n < data.length; n++) {
            res[n] = (byte) (data[n] ^ ks[n]);
        }
        return res;
    }

    /** Giải mã: RC4 đối xứng nên giống encrypt (cần đúng vị trí keystream, xem {@link #reset()}). */
    public byte[] decrypt(byte[] data) {
        return encrypt(data);
    }

    /** Tiện ích: mã hóa/giải mã một lần với keystream bắt đầu từ đầu. */
    public static byte[] crypt(byte[] key, byte[] data) {
        return new RC4(key).encrypt(data);
    }

    // ---- Tiện ích byte/hex ----

    public static String toHex(byte[] data) {
        StringBuilder sb = new StringBuilder(data.length * 2);
        for (byte b : data) {
            sb.append(String.format("%02x", b & 0xFF));
        }
        return sb.toString();
    }

    /** Chuyển chuỗi hex (cho phép khoảng trắng) thành byte[]; sai định dạng ném IllegalArgumentException. */
    public static byte[] fromHex(String hex) {
        if (hex == null) {
            throw new IllegalArgumentException("Chuỗi hex không được null");
        }
        String h = hex.replaceAll("\\s+", "");
        if (h.length() % 2 != 0 || !h.matches("[0-9a-fA-F]*")) {
            throw new IllegalArgumentException("Chuỗi hex không hợp lệ");
        }
        byte[] res = new byte[h.length() / 2];
        for (int n = 0; n < res.length; n++) {
            res[n] = (byte) Integer.parseInt(h.substring(2 * n, 2 * n + 2), 16);
        }
        return res;
    }
}

