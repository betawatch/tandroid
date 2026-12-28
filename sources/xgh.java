// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class xgh {
    public static final Object a(long j, uy2 uy2Var) {
        if (j > 0) {
            lc1 lc1Var = new lc1(1, dph.a(uy2Var));
            lc1Var.s();
            if (j < Long.MAX_VALUE) {
                b(lc1Var.e).b(j, lc1Var);
            }
            Object q = lc1Var.q();
            if (q == qz2.a) {
                return q;
            }
        }
        return j4f.a;
    }

    public static final gh3 b(hz2 hz2Var) {
        fz2 fz2Var = hz2Var.get(dm5.b);
        gh3 gh3Var = fz2Var instanceof gh3 ? (gh3) fz2Var : null;
        return gh3Var == null ? qd3.a : gh3Var;
    }
}
