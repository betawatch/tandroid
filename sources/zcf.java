// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class zcf {
    public static long a(s68 s68Var, int i, int i2) {
        s68Var.N(i);
        if (s68Var.a() < 5) {
            return -9223372036854775807L;
        }
        int m = s68Var.m();
        if ((8388608 & m) != 0 || ((2096896 & m) >> 8) != i2 || (m & 32) == 0 || s68Var.A() < 7 || s68Var.a() < 7 || (s68Var.A() & 16) != 16) {
            return -9223372036854775807L;
        }
        s68Var.k(0, 6, new byte[6]);
        return ((r0[0] & 255) << 25) | ((r0[1] & 255) << 17) | ((r0[2] & 255) << 9) | ((r0[3] & 255) << 1) | ((r0[4] & 255) >> 7);
    }
}
