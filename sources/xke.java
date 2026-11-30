// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class xke {
    public static final Object a(long j, ix2 ix2Var) {
        if (j > 0) {
            xa1 xa1Var = new xa1(1, use.a(ix2Var));
            xa1Var.s();
            if (j < Long.MAX_VALUE) {
                b(xa1Var.e).b(j, xa1Var);
            }
            Object q = xa1Var.q();
            if (q == ey2.a) {
                return q;
            }
        }
        return xbc.a;
    }

    public static final ee3 b(vx2 vx2Var) {
        tx2 tx2Var = vx2Var.get(zj2.b);
        ee3 ee3Var = tx2Var instanceof ee3 ? (ee3) tx2Var : null;
        return ee3Var == null ? kb3.a : ee3Var;
    }
}
