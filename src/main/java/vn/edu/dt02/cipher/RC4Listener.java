package vn.edu.dt02.cipher;

/**
 * Giao diện nhận trạng thái trung gian của RC4 (dùng cho chế độ hiển thị từng bước).
 * Người làm RC4Trace chỉ cần implements và override các hàm cần dùng.
 *
 * Mọi mảng S truyền vào đây đều là BẢN SAO, nên đọc hay sửa cũng không ảnh hưởng thuật toán.
 * Tác giả: Song Khuyên.
 */
public interface RC4Listener {

    /** Bắt đầu KSA với khóa này (bản sao của khóa). */
    default void onKsaStart(byte[] key) {
    }

    /**
     * Sau mỗi bước KSA (i = 0..255): đã hoán đổi S[i] và S[j].
     * sCopy là trạng thái S sau khi hoán đổi.
     */
    default void onKsaStep(int i, int j, int[] sCopy) {
    }

    /** KSA kết thúc; sCopy là trạng thái S ban đầu của PRGA. */
    default void onKsaEnd(int[] sCopy) {
    }

    /**
     * Sau mỗi byte keystream được sinh trong PRGA.
     *
     * @param n     thứ tự byte keystream (bắt đầu từ 1)
     * @param i     chỉ số i sau khi tăng
     * @param j     chỉ số j sau khi cập nhật
     * @param t     chỉ số lấy byte keystream: t = (S[i] + S[j]) mod 256
     * @param k     byte keystream K = S[t] (0..255)
     * @param sCopy trạng thái S sau khi hoán đổi S[i] và S[j]
     */
    default void onPrgaStep(long n, int i, int j, int t, int k, int[] sCopy) {
    }
}
