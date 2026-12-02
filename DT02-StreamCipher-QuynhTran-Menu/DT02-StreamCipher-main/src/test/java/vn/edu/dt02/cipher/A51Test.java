
package vn.edu.dt02.cipher;

import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class A51Test {

    private byte[] validKey() {
        return "12345678".getBytes(StandardCharsets.UTF_8);
    }

    // 1. Kiểm tra mã hóa và giải mã
    @Test
    void testEncryptDecrypt() {
        byte[] key = validKey();
        byte[] plaintext = "Hello A5/1".getBytes(StandardCharsets.UTF_8);

        byte[] ciphertext = new A51(key).encrypt(plaintext);
        byte[] decrypted = new A51(key).decrypt(ciphertext);

        assertArrayEquals(plaintext, decrypted);
    }

    // 2. Kiểm tra độ dài keystream
    @Test
    void testKeystreamLength() {
        byte[] keystream = new A51(validKey()).generateKeystream(16);

        assertEquals(16, keystream.length);
    }

    // 3. Cùng khóa phải tạo cùng keystream
    @Test
    void testSameKeyProducesSameKeystream() {
        byte[] key = validKey();

        byte[] first = new A51(key).generateKeystream(16);
        byte[] second = new A51(key).generateKeystream(16);

        assertArrayEquals(first, second);
    }

    // 4. Kiểm tra sinh Trace
    @Test
    void testTraceGeneration() {
        A51 a51 = new A51(validKey());
        a51.enableTrace();

        a51.generateKeystream(2);

        assertEquals(16, a51.getTrace().size());

        A51TraceStep firstStep = a51.getTrace().get(0);

        assertNotNull(firstStep.getBefore());
        assertNotNull(firstStep.getAfter());

        assertTrue(firstStep.getMajorityBit() == 0
                || firstStep.getMajorityBit() == 1);

        assertTrue(firstStep.getKeystreamBit() == 0
                || firstStep.getKeystreamBit() == 1);
    }

    // 5. Mặc định Trace bị tắt
    @Test
    void testTraceDisabled() {
        A51 a51 = new A51(validKey());

        a51.generateKeystream(1);

        assertEquals(0, a51.getTrace().size());
    }

    // 6. Kiểm tra tắt Trace
    @Test
    void testDisableTrace() {
        A51 a51 = new A51(validKey());

        a51.enableTrace();
        a51.generateKeystream(1);

        assertEquals(8, a51.getTrace().size());

        a51.disableTrace();
        a51.generateKeystream(1);

        assertEquals(8, a51.getTrace().size());
    }

    // 7. Từ chối khóa null
    @Test
    void testNullKeyRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new A51(null));
    }

    // 8. Từ chối khóa ngắn hơn 8 byte
    @Test
    void testShortKeyRejected() {
        byte[] shortKey = new byte[7];

        assertThrows(IllegalArgumentException.class,
                () -> new A51(shortKey));
    }

    // 9. Từ chối khóa dài hơn 8 byte
    @Test
    void testLongKeyRejected() {
        byte[] longKey = new byte[9];

        assertThrows(IllegalArgumentException.class,
                () -> new A51(longKey));
    }

    // 10. Từ chối độ dài keystream âm
    @Test
    void testNegativeKeystreamLengthRejected() {
        A51 a51 = new A51(validKey());

        assertThrows(IllegalArgumentException.class,
                () -> a51.generateKeystream(-1));
    }

    // 11. Keystream có độ dài bằng 0
    @Test
    void testZeroKeystreamLength() {
        A51 a51 = new A51(validKey());

        byte[] result = a51.generateKeystream(0);

        assertNotNull(result);
        assertEquals(0, result.length);
    }

    // 12. Từ chối dữ liệu mã hóa null
    @Test
    void testEncryptNullRejected() {
        A51 a51 = new A51(validKey());

        assertThrows(IllegalArgumentException.class,
                () -> a51.encrypt(null));
    }

    // 13. Từ chối dữ liệu giải mã null
    @Test
    void testDecryptNullRejected() {
        A51 a51 = new A51(validKey());

        assertThrows(IllegalArgumentException.class,
                () -> a51.decrypt(null));
    }

    // 14. Mã hóa dữ liệu rỗng
    @Test
    void testEncryptEmptyData() {
        byte[] result = new A51(validKey()).encrypt(new byte[0]);

        assertNotNull(result);
        assertEquals(0, result.length);
    }

    // 15. Giải mã dữ liệu rỗng
    @Test
    void testDecryptEmptyData() {
        byte[] result = new A51(validKey()).decrypt(new byte[0]);

        assertNotNull(result);
        assertEquals(0, result.length);
    }

    // 16. Kiểm tra kích thước ba thanh ghi
    @Test
    void testRegisterLengths() {
        A51State state = new A51(validKey()).getCurrentState();

        assertEquals(19, state.getR1().length);
        assertEquals(22, state.getR2().length);
        assertEquals(23, state.getR3().length);
    }

    // 17. Các bit trong thanh ghi chỉ có giá trị 0 hoặc 1
    @Test
    void testRegisterBitsAreBinary() {
        A51State state = new A51(validKey()).getCurrentState();

        for (int bit : state.getR1()) {
            assertTrue(bit == 0 || bit == 1);
        }

        for (int bit : state.getR2()) {
            assertTrue(bit == 0 || bit == 1);
        }

        for (int bit : state.getR3()) {
            assertTrue(bit == 0 || bit == 1);
        }
    }

    // 18. Kiểm tra trạng thái trả về không làm thay đổi thuật toán
    @Test
    void testCurrentStateReturnsDefensiveCopy() {
        A51 a51 = new A51(validKey());

        A51State state = a51.getCurrentState();
        int[] register = state.getR1();

        register[0] = 99;

        assertNotEquals(99, a51.getCurrentState().getR1()[0]);
    }

    // 19. Danh sách Trace trả về là bản sao
    @Test
    void testTraceReturnsDefensiveCopy() {
        A51 a51 = new A51(validKey());

        a51.enableTrace();
        a51.generateKeystream(1);

        List<A51TraceStep> trace = a51.getTrace();
        assertEquals(8, trace.size());

        trace.clear();

        assertEquals(8, a51.getTrace().size());
    }

    // 20. Bật Trace lần nữa sẽ xóa lịch sử Trace cũ
    @Test
    void testEnableTraceClearsPreviousTrace() {
        A51 a51 = new A51(validKey());

        a51.enableTrace();
        a51.generateKeystream(1);

        assertEquals(8, a51.getTrace().size());

        a51.enableTrace();

        assertEquals(0, a51.getTrace().size());
    }
}
