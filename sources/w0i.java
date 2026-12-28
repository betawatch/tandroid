// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class w0i {
    public static long a(z68 z68Var, int i, int i2) {
        z68Var.N(i);
        if (z68Var.a() < 5) {
            return -9223372036854775807L;
        }
        int m = z68Var.m();
        if ((8388608 & m) != 0 || ((2096896 & m) >> 8) != i2 || (m & 32) == 0 || z68Var.A() < 7 || z68Var.a() < 7 || (z68Var.A() & 16) != 16) {
            return -9223372036854775807L;
        }
        z68Var.k(0, 6, new byte[6]);
        return ((r0[0] & 255) << 25) | ((r0[1] & 255) << 17) | ((r0[2] & 255) << 9) | ((r0[3] & 255) << 1) | ((r0[4] & 255) >> 7);
    }
}
