package vn.edu.dt02.cipher;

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
 *
 * Chế độ từng bước: lớp này KHÔNG in gì ra màn hình. Khi bật chế độ từng bước
 * và có {@link RC4Listener}, trạng thái KSA/PRGA được gửi sang listener (dưới dạng bản sao).
 * Việc hiển thị/ghi log do RC4Trace đảm nhiệm.
 */
public class RC4 {

    private static final int N = 256;

    private final byte[] key;
    private final int[] s = new int[N];
    private int i;
    private int j;
    private long produced;

    private boolean trace;
    private RC4Listener listener;

    /** Khởi tạo RC4 với khóa 1..256 byte; chạy KSA ngay. Chế độ từng bước tắt. */
    public RC4(byte[] key) {
        this(key, null);
    }

    /**
     * Khởi tạo RC4 kèm listener. Nếu listener khác null thì chế độ từng bước được bật
     * ngay từ đầu, nên listener nhận được cả các bước của KSA trong constructor.
     */
    public RC4(byte[] key, RC4Listener listener) {
        if (key == null || key.length == 0 || key.length > N) {
            throw new IllegalArgumentException("Khóa RC4 phải dài từ 1 đến 256 byte");
        }
        this.key = Arrays.copyOf(key, key.length);
        this.listener = listener;
        this.trace = listener != null;
        ksa();
    }

    /** Đặt listener nhận trạng thái từng bước (null = không có). Áp dụng cho các thao tác sau đó. */
    public void setListener(RC4Listener listener) {
        this.listener = listener;
    }

    /**
     * Bật/tắt chế độ từng bước. Chỉ có tác dụng khi đã đặt listener.
     * Muốn quan sát cả KSA của một đối tượng đã tạo sẵn: setListener, setTrace(true), rồi {@link #reset()}.
     */
    public void setTrace(boolean enabled) {
        this.trace = enabled;
    }

    public boolean isTrace() {
        return trace;
    }

    private boolean tracing() {
        return trace && listener != null;
    }

    /** Chạy lại KSA với cùng khóa, đưa keystream về vị trí ban đầu. */
    public void reset() {
        ksa();
    }

    /** Trả về BẢN SAO của mảng S hiện tại (256 phần tử, giá trị 0..255). */
    public int[] getStateCopy() {
        return s.clone();
    }

    /** KSA: khởi tạo S = 0..255 rồi xáo trộn theo khóa. */
    private void ksa() {
        for (int k = 0; k < N; k++) {
            s[k] = k;
        }
        if (tracing()) {
            listener.onKsaStart(key.clone());
        }
        int jj = 0;
        for (int k = 0; k < N; k++) {
            jj = (jj + s[k] + (key[k % key.length] & 0xFF)) % N;
            swap(k, jj);
            if (tracing()) {
                listener.onKsaStep(k, jj, s.clone());
            }
        }
        if (tracing()) {
            listener.onKsaEnd(s.clone());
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
        if (tracing()) {
            listener.onPrgaStep(produced, i, j, idx, k, s.clone());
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
