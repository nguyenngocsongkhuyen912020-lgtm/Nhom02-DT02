package vn.edu.dt02.cipher;

import java.io.PrintStream;
import java.util.List;

/**
 * Hiển thị từng bước A5/1 từ danh sách A51TraceStep do A51 ghi lại.
 * Chỉ ĐỌC dữ liệu (getTrace() và getR1/R2/R3() đều trả về bản sao),
 * không tính lại và không sửa thuật toán.
 * <p>
 * Cách dùng:
 * A51 a51 = new A51(key);          // khóa đúng 8 byte
 * a51.enableTrace();               // phải gọi TRƯỚC khi sinh keystream
 * a51.generateKeystream(2);        // 2 byte = 16 bước trace
 * A51Trace.print(a51);             // in ra System.out
 */
public class A51Trace {

    private A51Trace() {
    }

    public static void print(A51 a51) {
        print(a51, System.out);
    }

    public static void print(A51 a51, PrintStream out) {
        print(a51.getTrace(), out);
    }

    public static void print(List<A51TraceStep> steps, PrintStream out) {
        if (steps == null || steps.isEmpty()) {
            out.println("(Không có dữ liệu Trace: hãy gọi enableTrace() trước generateKeystream(n))");
            return;
        }
        out.println("=== A5/1 (bản mô phỏng đơn giản hóa) - Sinh keystream từng bước ===");
        out.println("Lưu ý: không nạp số khung và không thực hiện quy trình khởi động chuẩn GSM;");
        out.println("       mô hình hiện tại chạy warmUp 64 nhịp theo quy tắc Majority.");
        out.println("       bit keystream được lấy từ trạng thái TRƯỚC khi dịch thanh ghi.");
        out.println("Quy tắc majority: thanh ghi nào có bit điều khiển trùng với bit đa số thì được dịch.");
        out.println("Thanh ghi hiển thị theo thứ tự phần tử mảng (chỉ số 0 ở bên trái).");
        StringBuilder ks = new StringBuilder();
        int n = 0;
        for (A51TraceStep s : steps) {
            n++;
            out.println("--- Bước " + n + " ---");
            out.println("  Trước : " + regs(s.getBefore()));
            out.println("  Bit keystream (lấy trước khi dịch) = " + s.getKeystreamBit());
            out.println("  Majority = " + s.getMajorityBit());
            out.println("  Dịch  : R1=" + yn(s.isShiftedR1())
                    + "  R2=" + yn(s.isShiftedR2())
                    + "  R3=" + yn(s.isShiftedR3()));
            out.println("  Sau   : " + regs(s.getAfter()));
            ks.append(s.getKeystreamBit());
        }
        out.println("=== Keystream (" + n + " bit): " + ks + " ===");
    }

    // ---------- tiện ích ----------

    private static String regs(A51State st) {
        return "R1=" + bits(st.getR1()) + " (" + st.getR1().length + " bit)"
                + "  R2=" + bits(st.getR2()) + " (" + st.getR2().length + " bit)"
                + "  R3=" + bits(st.getR3()) + " (" + st.getR3().length + " bit)";
    }

    private static String bits(int[] reg) {
        StringBuilder sb = new StringBuilder();
        for (int b : reg) sb.append(b);
        return sb.toString();
    }

    private static String yn(boolean shifted) {
        return shifted ? "có" : "không";
    }
}