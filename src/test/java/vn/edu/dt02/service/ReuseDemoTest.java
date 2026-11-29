
package vn.edu.dt02.service;

import org.junit.jupiter.api.Test;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;

class ReuseDemoTest {

    private static final byte[] P1 =
            "HELLO".getBytes(StandardCharsets.UTF_8);

    private static final byte[] P2 =
            "WORLD".getBytes(StandardCharsets.UTF_8);

    private static final byte[] KEYSTREAM = {
            0x12, 0x34, 0x56, 0x78, (byte) 0x9A
    };

    // TC01: XOR hai mang byte
    @Test
    void testXor() {
        byte[] a = {0x0F, 0x55};
        byte[] b = {0x33, 0x0F};

        byte[] expected = {0x3C, 0x5A};

        assertArrayEquals(
                expected, ReuseDemo.xor(a, b));
    }

    // TC02: A XOR A = 0
    @Test
    void testXorWithItself() {
        byte[] data = {0x12, 0x34, 0x56};

        assertArrayEquals(
                new byte[]{0, 0, 0},
                ReuseDemo.xor(data, data));
    }

    // TC03: XOR hai mang khac do dai
    @Test
    void testXorDifferentLengths() {
        assertThrows(
                IllegalArgumentException.class,
                () -> ReuseDemo.xor(
                        new byte[]{1, 2},
                        new byte[]{3}));
    }

    // TC04: XOR du lieu null
    @Test
    void testXorNullInput() {
        assertThrows(
                IllegalArgumentException.class,
                () -> ReuseDemo.xor(
                        null, new byte[]{1}));

        assertThrows(
                IllegalArgumentException.class,
                () -> ReuseDemo.xor(
                        new byte[]{1}, null));
    }

    // TC05: Kiem tra ban ma mau
    @Test
    void testEncryption() {
        byte[] expected = {
                0x5A, 0x71, 0x1A, 0x34, (byte) 0xD5
        };

        assertArrayEquals(
                expected,
                ReuseDemo.encrypt(P1, KEYSTREAM));
    }

    // TC06: Ma hoa va giai ma bang XOR
    @Test
    void testEncryptionDecryption() {
        byte[] ciphertext =
                ReuseDemo.encrypt(P1, KEYSTREAM);

        byte[] recovered =
                ReuseDemo.encrypt(ciphertext, KEYSTREAM);

        assertArrayEquals(P1, recovered);
    }

    // TC07: Keystream dai hon ban ro
    @Test
    void testLongerKeystream() {
        byte[] plaintext = {0x10, 0x20};
        byte[] key = {0x01, 0x02, 0x03};

        assertArrayEquals(
                new byte[]{0x11, 0x22},
                ReuseDemo.encrypt(plaintext, key));
    }

    // TC08: Keystream qua ngan
    @Test
    void testShortKeystream() {
        assertThrows(
                IllegalArgumentException.class,
                () -> ReuseDemo.encrypt(
                        P1, new byte[]{1, 2}));
    }

    // TC09: Ma hoa du lieu null
    @Test
    void testEncryptionNullInput() {
        assertThrows(
                IllegalArgumentException.class,
                () -> ReuseDemo.encrypt(
                        null, KEYSTREAM));

        assertThrows(
                IllegalArgumentException.class,
                () -> ReuseDemo.encrypt(P1, null));
    }

    // TC10: C1 XOR C2 = P1 XOR P2
    @Test
    void testKeystreamReuseProperty() {
        byte[] c1 =
                ReuseDemo.encrypt(P1, KEYSTREAM);

        byte[] c2 =
                ReuseDemo.encrypt(P2, KEYSTREAM);

        byte[] expected = {
                0x1F, 0x0A, 0x1E, 0x00, 0x0B
        };

        byte[] cipherXor =
                ReuseDemo.compareCiphertexts(c1, c2);

        assertArrayEquals(expected, cipherXor);

        assertArrayEquals(
                ReuseDemo.xor(P1, P2),
                cipherXor);
    }

    // TC11: Hai ban ma khac do dai
    @Test
    void testDifferentCiphertextLengths() {
        byte[] c1 = {0x12, 0x34, 0x56};
        byte[] c2 = {0x01, 0x02};

        assertArrayEquals(
                new byte[]{0x13, 0x36},
                ReuseDemo.compareCiphertexts(c1, c2));
    }

    // TC12: Khoi phuc mot phan ban ro
    @Test
    void testPartialPlaintextRecovery() {
        byte[] c1 =
                ReuseDemo.encrypt(P1, KEYSTREAM);

        byte[] c2 =
                ReuseDemo.encrypt(P2, KEYSTREAM);

        byte[] known =
                "HEL".getBytes(StandardCharsets.UTF_8);

        byte[] expected =
                "WOR".getBytes(StandardCharsets.UTF_8);

        assertArrayEquals(
                expected,
                ReuseDemo.recoverPartialPlaintext(
                        c1, c2, known));
    }

    // TC13: Ban ro da biet vuot do dai chung
    @Test
    void testKnownPlaintextTooLong() {
        byte[] c1 = {1, 2};
        byte[] c2 = {3, 4};
        byte[] known = {5, 6, 7};

        assertThrows(
                IllegalArgumentException.class,
                () -> ReuseDemo.recoverPartialPlaintext(
                        c1, c2, known));
    }

    // TC14: Du lieu rong
    @Test
    void testEmptyInput() {
        byte[] empty = new byte[0];

        assertArrayEquals(
                empty,
                ReuseDemo.xor(empty, empty));

        assertArrayEquals(
                empty,
                ReuseDemo.encrypt(empty, KEYSTREAM));

        assertArrayEquals(
                empty,
                ReuseDemo.compareCiphertexts(empty, P1));

        assertArrayEquals(
                empty,
                ReuseDemo.recoverPartialPlaintext(
                        P1, P2, empty));
    }

    // TC15: Chuyen byte sang Hex
    @Test
    void testToHex() {
        byte[] data = {
                0x00, 0x0F, (byte) 0xFF
        };

        assertEquals(
                "00 0F FF",
                ReuseDemo.toHex(data));
    }
    // TC16: Chay kich ban mac dinh
    @Test
    void testDefaultDemo() {
        assertDoesNotThrow(() -> ReuseDemo.runDemo());
    }

    // TC17: Chay kich ban tuy chinh khac do dai
    @Test
    void testCustomDemo() {
        assertDoesNotThrow(() ->
                ReuseDemo.runDemo(
                        "CAT", "HOUSE", KEYSTREAM, 2));
    }

    // TC18: Do dai ban ro da biet am
    @Test
    void testNegativeKnownLength() {
        assertThrows(
                IllegalArgumentException.class,
                () -> ReuseDemo.runDemo(
                        "CAT", "HOUSE", KEYSTREAM, -1));
    }

    // TC19: Do dai ban ro da biet vuot gioi han
    @Test
    void testInvalidKnownLength() {
        assertThrows(
                IllegalArgumentException.class,
                () -> ReuseDemo.runDemo(
                        "CAT", "HOUSE", KEYSTREAM, 4));
    }

    // TC20: Du lieu dau vao null
    @Test
    void testDemoNullInput() {
        assertThrows(
                IllegalArgumentException.class,
                () -> ReuseDemo.runDemo(
                        null, "WORLD", KEYSTREAM, 3));

        assertThrows(
                IllegalArgumentException.class,
                () -> ReuseDemo.runDemo(
                        "HELLO", null, KEYSTREAM, 3));

        assertThrows(
                IllegalArgumentException.class,
                () -> ReuseDemo.runDemo(
                        "HELLO", "WORLD", null, 3));
    }
}
