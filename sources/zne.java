// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class zne {
    public static final Object a(long j, dy2 dy2Var) {
        if (j > 0) {
            jb1 jb1Var = new jb1(1, sve.a(dy2Var));
            jb1Var.s();
            if (j < Long.MAX_VALUE) {
                b(jb1Var.e).b(j, jb1Var);
            }
            Object q = jb1Var.q();
            if (q == zy2.a) {
                return q;
            }
        }
        return jec.a;
    }

    public static final cf3 b(qy2 qy2Var) {
        oy2 oy2Var = qy2Var.get(tk2.b);
        cf3 cf3Var = oy2Var instanceof cf3 ? (cf3) oy2Var : null;
        return cf3Var == null ? hc3.a : cf3Var;
    }
}
