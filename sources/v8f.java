// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class v8f {
    public static final Object a(tz9 tz9Var, tz9 tz9Var2, bv4 bv4Var) {
        Object pr2Var;
        Object C;
        try {
            rdc.a(2, bv4Var);
            pr2Var = bv4Var.invoke(tz9Var2, tz9Var);
        } catch (Throwable th) {
            pr2Var = new pr2(th, false);
        }
        tz2 tz2Var = tz2.a;
        if (pr2Var == tz2Var || (C = tz9Var.C(pr2Var)) == vld.b) {
            return tz2Var;
        }
        if (C instanceof pr2) {
            throw ((pr2) C).a;
        }
        return vld.a(C);
    }
}
