package vn.edu.dt02.cipher;

import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class A51Test {

    @Test
    void testEncryptDecrypt() {
        byte[] key = "12345678".getBytes(StandardCharsets.UTF_8);
        byte[] plaintext = "Hello A5/1".getBytes(StandardCharsets.UTF_8);

        A51 encryptor = new A51(key);
        byte[] ciphertext = encryptor.encrypt(plaintext);

        A51 decryptor = new A51(key);
        byte[] decrypted = decryptor.decrypt(ciphertext);

        assertArrayEquals(plaintext, decrypted);
    }

    @Test
    void testKeystreamLength() {
        byte[] key = "12345678".getBytes(StandardCharsets.UTF_8);

        A51 a51 = new A51(key);
        byte[] keystream = a51.generateKeystream(16);

        assertEquals(16, keystream.length);
    }

    @Test
    void testSameKeyProducesSameKeystream() {
        byte[] key = "12345678".getBytes(StandardCharsets.UTF_8);

        A51 a51_1 = new A51(key);
        A51 a51_2 = new A51(key);

        byte[] keystream1 = a51_1.generateKeystream(16);
        byte[] keystream2 = a51_2.generateKeystream(16);

        assertTrue(Arrays.equals(keystream1, keystream2));
    }
    @Test
    void testTraceGeneration() {
        byte[] key = "12345678".getBytes(StandardCharsets.UTF_8);

        A51 a51 = new A51(key);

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

    @Test
    void testTraceDisabled() {
        byte[] key = "12345678".getBytes(StandardCharsets.UTF_8);

        A51 a51 = new A51(key);

        a51.generateKeystream(1);

        assertEquals(0, a51.getTrace().size());
    }
    @Test
    void testDisableTrace() {
        byte[] key = "12345678".getBytes(StandardCharsets.UTF_8);

        A51 a51 = new A51(key);

        a51.enableTrace();
        a51.generateKeystream(1);

        assertEquals(8, a51.getTrace().size());

        a51.disableTrace();
        a51.generateKeystream(1);

        // Sau khi tắt Trace, số bước được lưu không tăng thêm
        assertEquals(8, a51.getTrace().size());
    }

}