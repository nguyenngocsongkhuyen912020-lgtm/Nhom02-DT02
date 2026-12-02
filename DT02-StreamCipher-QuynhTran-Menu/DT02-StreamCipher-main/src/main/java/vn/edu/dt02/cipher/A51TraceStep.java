package vn.edu.dt02.cipher;

public class A51TraceStep {

    private final A51State before;
    private final A51State after;
    private final int majorityBit;
    private final boolean shiftedR1;
    private final boolean shiftedR2;
    private final boolean shiftedR3;
    private final int keystreamBit;

    public A51TraceStep(
            A51State before,
            A51State after,
            int majorityBit,
            boolean shiftedR1,
            boolean shiftedR2,
            boolean shiftedR3,
            int keystreamBit) {

        this.before = before;
        this.after = after;
        this.majorityBit = majorityBit;
        this.shiftedR1 = shiftedR1;
        this.shiftedR2 = shiftedR2;
        this.shiftedR3 = shiftedR3;
        this.keystreamBit = keystreamBit;
    }

    public A51State getBefore() {
        return before;
    }

    public A51State getAfter() {
        return after;
    }

    public int getMajorityBit() {
        return majorityBit;
    }

    public boolean isShiftedR1() {
        return shiftedR1;
    }

    public boolean isShiftedR2() {
        return shiftedR2;
    }

    public boolean isShiftedR3() {
        return shiftedR3;
    }

    public int getKeystreamBit() {
        return keystreamBit;
    }
}
