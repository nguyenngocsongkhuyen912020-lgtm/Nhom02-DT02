package vn.edu.dt02.cipher;

import java.util.Arrays;

public class A51State {

    private final int[] r1;
    private final int[] r2;
    private final int[] r3;

    public A51State(int[] r1, int[] r2, int[] r3) {
        this.r1 = Arrays.copyOf(r1, r1.length);
        this.r2 = Arrays.copyOf(r2, r2.length);
        this.r3 = Arrays.copyOf(r3, r3.length);
    }

    public int[] getR1() {
        return Arrays.copyOf(r1, r1.length);
    }

    public int[] getR2() {
        return Arrays.copyOf(r2, r2.length);
    }

    public int[] getR3() {
        return Arrays.copyOf(r3, r3.length);
    }
}