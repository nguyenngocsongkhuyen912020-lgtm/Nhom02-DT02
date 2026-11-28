package vn.edu.dt02.cipher;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import org.junit.jupiter.api.Test;

/** Kiểm thử RC4 (JUnit 5). Vector thử và nguồn: xem tests/rc4-test-vectors.md. */
class RC4Test {

    private static byte[] ascii(String s) {
        return s.getBytes(StandardCharsets.US_ASCII);
    }

    private static byte[] seq(int from, int to) { // các byte from..to
        byte[] r = new byte[to - from + 1];
        for (int n = 0; n < r.length; n++) {
            r[n] = (byte) (from + n);
        }
        return r;
    }

    // ---- Vector chuẩn (Wikipedia) ----

    @Test
    void wikipediaKeyPlaintext() {
        assertEquals("bbf316e8d940af0ad3", RC4.toHex(RC4.crypt(ascii("Key"), ascii("Plaintext"))));
    }

    @Test
    void wikipediaWikiPedia() {
        assertEquals("1021bf0420", RC4.toHex(RC4.crypt(ascii("Wiki"), ascii("pedia"))));
    }

    @Test
    void wikipediaSecretAttackAtDawn() {
        assertEquals("45a01f645fc35b383552544b9bf5",
                RC4.toHex(RC4.crypt(ascii("Secret"), ascii("Attack at dawn"))));
    }

    // ---- Vector chuẩn (RFC 6229, offset 0, 16 byte keystream đầu) ----

    @Test
    void rfc6229Key40bit() {
        byte[] ks = new RC4(seq(1, 5)).generateKeystream(16);
        assertEquals("b2396305f03dc027ccc3524a0a1118a8", RC4.toHex(ks));
    }

    @Test
    void rfc6229Key64bit() {
        byte[] ks = new RC4(seq(1, 8)).generateKeystream(16);
        assertEquals("97ab8a1bf0afb96132f2f67258da15a8", RC4.toHex(ks));
    }

    @Test
    void rfc6229Key128bit() {
        byte[] ks = new RC4(seq(1, 16)).generateKeystream(16);
        assertEquals("9ac7cc9a609d1ef7b2932899cde41b97", RC4.toHex(ks));
    }

    // ---- Chức năng ----

    @Test
    void decryptRestoresPlaintext() {
        byte[] key = ascii("Key");
        byte[] plain = ascii("Plaintext");
        byte[] cipher = new RC4(key).encrypt(plain);
        assertArrayEquals(plain, new RC4(key).decrypt(cipher));
    }

    @Test
    void keystreamContinuesAcrossCalls() {
        byte[] key = ascii("Key");
        byte[] whole = new RC4(key).generateKeystream(10);
        RC4 r = new RC4(key);
        byte[] a = r.generateKeystream(4);
        byte[] b = r.generateKeystream(6);
        byte[] joined = new byte[10];
        System.arraycopy(a, 0, joined, 0, 4);
        System.arraycopy(b, 0, joined, 4, 6);
        assertArrayEquals(whole, joined);
    }

    @Test
    void resetRestartsKeystream() {
        RC4 r = new RC4(ascii("Key"));
        byte[] first = r.generateKeystream(8);
        r.reset();
        assertArrayEquals(first, r.generateKeystream(8));
    }

    @Test
    void emptyDataGivesEmptyOutput() {
        assertEquals(0, new RC4(ascii("Key")).encrypt(new byte[0]).length);
    }

    @Test
    void keyIsCopiedNotShared() {
        byte[] key = ascii("Key");
        RC4 r = new RC4(key);
        Arrays.fill(key, (byte) 0); // sửa mảng khóa bên ngoài
        r.reset();
        assertEquals("bbf316e8d940af0ad3", RC4.toHex(r.encrypt(ascii("Plaintext"))));
    }

    // ---- Đầu vào không hợp lệ / biên ----

    @Test
    void invalidKeyIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new RC4(null));
        assertThrows(IllegalArgumentException.class, () -> new RC4(new byte[0]));
        assertThrows(IllegalArgumentException.class, () -> new RC4(new byte[257]));
    }

    @Test
    void keyOf256BytesIsAccepted() {
        assertEquals(4, new RC4(new byte[256]).generateKeystream(4).length);
    }

    @Test
    void nullDataIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new RC4(ascii("Key")).encrypt(null));
    }

    @Test
    void negativeKeystreamLengthIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new RC4(ascii("Key")).generateKeystream(-1));
    }

    @Test
    void invalidHexIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> RC4.fromHex("abc"));   // lẻ ký tự
        assertThrows(IllegalArgumentException.class, () -> RC4.fromHex("zz"));    // ký tự lạ
        assertThrows(IllegalArgumentException.class, () -> RC4.fromHex(null));
    }

    @Test
    void hexRoundTrip() {
        byte[] data = {0, 1, (byte) 0xab, (byte) 0xff};
        assertEquals("0001abff", RC4.toHex(data));
        assertArrayEquals(data, RC4.fromHex("00 01 ab FF"));
    }

    // ---- Chế độ từng bước (listener) ----

    private static class Counter implements RC4Listener {
        int ksaStart, ksaSteps, ksaEnd, prgaSteps;
        long lastN;

        @Override public void onKsaStart(byte[] key) { ksaStart++; }
        @Override public void onKsaStep(int i, int j, int[] sCopy) { ksaSteps++; }
        @Override public void onKsaEnd(int[] sCopy) { ksaEnd++; }
        @Override public void onPrgaStep(long n, int i, int j, int t, int k, int[] sCopy) {
            prgaSteps++;
            lastN = n;
        }
    }

    @Test
    void listenerReceivesAllSteps() {
        Counter c = new Counter();
        RC4 r = new RC4(ascii("Key"), c);
        r.generateKeystream(5);
        assertEquals(1, c.ksaStart);
        assertEquals(256, c.ksaSteps);
        assertEquals(1, c.ksaEnd);
        assertEquals(5, c.prgaSteps);
        assertEquals(5, c.lastN);
    }

    @Test
    void traceOffMeansNoCallbacks() {
        Counter c = new Counter();
        RC4 r = new RC4(ascii("Key"), c);
        int ksaBefore = c.ksaSteps;
        r.setTrace(false);
        r.generateKeystream(5);
        assertEquals(ksaBefore, c.ksaSteps);
        assertEquals(0, c.prgaSteps);
    }

    @Test
    void listenerReportsCorrectKeystreamByte() {
        final int[] firstK = {-1};
        RC4Listener l = new RC4Listener() {
            @Override
            public void onPrgaStep(long n, int i, int j, int t, int k, int[] sCopy) {
                if (n == 1) {
                    firstK[0] = k;
                }
            }
        };
        byte[] ks = new RC4(ascii("Key"), l).generateKeystream(1);
        assertEquals(ks[0] & 0xFF, firstK[0]);
    }

    @Test
    void changingStateCopyDoesNotAffectAlgorithm() {
        RC4Listener vandal = new RC4Listener() {
            @Override
            public void onKsaStep(int i, int j, int[] sCopy) {
                Arrays.fill(sCopy, 0);
            }

            @Override
            public void onPrgaStep(long n, int i, int j, int t, int k, int[] sCopy) {
                Arrays.fill(sCopy, 0);
            }
        };
        byte[] expected = new RC4(ascii("Key")).generateKeystream(16);
        byte[] actual = new RC4(ascii("Key"), vandal).generateKeystream(16);
        assertArrayEquals(expected, actual);
    }

    @Test
    void getStateCopyIsACopy() {
        RC4 r = new RC4(ascii("Key"));
        int[] s = r.getStateCopy();
        assertEquals(256, s.length);
        int before = s[0];
        s[0] = before == 0 ? 1 : 0;
        assertEquals(before, r.getStateCopy()[0]);
        // S là hoán vị của 0..255
        int[] sorted = r.getStateCopy();
        Arrays.sort(sorted);
        for (int n = 0; n < 256; n++) {
            assertTrue(sorted[n] == n);
        }
    }
}
