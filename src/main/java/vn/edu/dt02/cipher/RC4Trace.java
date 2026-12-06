
package vn.edu.dt02.cipher;

import java.io.PrintStream;

public class RC4Trace implements RC4Listener {

    public enum Detail {
        COMPACT,
        FULL
    }

    private static final int PREVIEW = 16;

    private final PrintStream out;
    private final Detail detail;
    private final int ksaInterval;

    private int ksaCount = 0;

    // Constructor mặc định
    public RC4Trace() {
        this(System.out, Detail.COMPACT, 32);
    }

    // Constructor tùy chỉnh mức hiển thị
    public RC4Trace(PrintStream out, Detail detail) {
        this(out, detail, 32);
    }

    public RC4Trace(PrintStream out, Detail detail, int ksaInterval) {
        this.out = out;
        this.detail = detail;
        this.ksaInterval = Math.max(1, ksaInterval);
    }

    // ================= KSA =================

    @Override
    public void onKsaStart(byte[] key) {
        ksaCount = 0;

        out.println("\n========== RC4 TRACE ==========");
        out.println("GIAI DOAN KSA - KHOI TAO VA XAO TRON S");
        out.println("Khoa: " + formatKey(key));
        out.println("Muc chi tiet: " + detail);
    }

    @Override
    public void onKsaStep(int i, int j, int[] sCopy) {
        ksaCount++;

        boolean show = detail == Detail.FULL
                || ksaCount == 1
                || ksaCount % ksaInterval == 0
                || ksaCount == 256;

        if (!show) {
            return;
        }

        out.printf(
                "[KSA #%03d] i=%d, j=%d | Hoan doi S[%d] va S[%d]%n",
                ksaCount, i, j, i, j
        );

        out.println("S = " + formatS(sCopy));
    }

    @Override
    public void onKsaEnd(int[] sCopy) {
        out.println("\nKET THUC KSA");
        out.println("Tong so buoc: " + ksaCount);
        out.println("Trang thai S: " + formatS(sCopy));
    }

    // ================= PRGA =================

    @Override
    public void onPrgaStep(long n, int i, int j,
                           int t, int k, int[] sCopy) {

        if (n == 1) {
            out.println("\nGIAI DOAN PRGA - SINH KEYSTREAM");
        }

        out.printf(
                "[PRGA #%03d] i=%d, j=%d, t=%d, Keystream K=0x%02X (%d)%n",
                n, i, j, t, k & 0xFF, k & 0xFF
        );

        out.println("S = " + formatS(sCopy));
    }

    // ================= HIEN THI DU LIEU =================

    private String formatKey(byte[] key) {
        if (key == null) {
            return "(null)";
        }

        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < key.length; i++) {
            if (i > 0) {
                sb.append(" ");
            }
            sb.append(String.format("%02X", key[i] & 0xFF));
        }
        return sb.append("]").toString();
    }

    private String formatS(int[] s) {
        if (s == null) {
            return "(null)";
        }

        StringBuilder sb = new StringBuilder("[");
        int limit = detail == Detail.FULL
                ? s.length
                : Math.min(PREVIEW, s.length);

        for (int i = 0; i < limit; i++) {
            if (i > 0) {
                sb.append(" ");
            }
            sb.append(s[i] & 0xFF);
        }

        if (limit < s.length) {
            sb.append(" ... con ")
                    .append(s.length - limit)
                    .append(" phan tu");
        }

        return sb.append("]").toString();
    }
}
