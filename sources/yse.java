// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class yse {
    public static final Object a(long j, qz2 qz2Var) {
        if (j > 0) {
            jc1 jc1Var = new jc1(1, t0f.a(qz2Var));
            jc1Var.s();
            if (j < Long.MAX_VALUE) {
                b(jc1Var.e).b(j, jc1Var);
            }
            Object q = jc1Var.q();
            if (q == m03.a) {
                return q;
            }
        }
        return fjc.a;
    }

    public static final rg3 b(d03 d03Var) {
        b03 b03Var = d03Var.get(bm2.b);
        rg3 rg3Var = b03Var instanceof rg3 ? (rg3) b03Var : null;
        return rg3Var == null ? xd3.a : rg3Var;
    }
}
