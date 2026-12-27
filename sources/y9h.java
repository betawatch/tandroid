// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class y9h {
    public static long a(te8 te8Var, int i, int i2) {
        te8Var.N(i);
        if (te8Var.a() < 5) {
            return -9223372036854775807L;
        }
        int m = te8Var.m();
        if ((8388608 & m) != 0 || ((2096896 & m) >> 8) != i2 || (m & 32) == 0 || te8Var.A() < 7 || te8Var.a() < 7 || (te8Var.A() & 16) != 16) {
            return -9223372036854775807L;
        }
        te8Var.k(0, 6, new byte[6]);
        return ((r0[0] & 255) << 25) | ((r0[1] & 255) << 17) | ((r0[2] & 255) << 9) | ((r0[3] & 255) << 1) | ((r0[4] & 255) >> 7);
    }
}
