// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class v8f {
    public static final Object a(sz9 sz9Var, sz9 sz9Var2, zu4 zu4Var) {
        Object or2Var;
        Object C;
        try {
            qdc.a(2, zu4Var);
            or2Var = zu4Var.invoke(sz9Var2, sz9Var);
        } catch (Throwable th) {
            or2Var = new or2(th, false);
        }
        sz2 sz2Var = sz2.a;
        if (or2Var == sz2Var || (C = sz9Var.C(or2Var)) == vld.b) {
            return sz2Var;
        }
        if (C instanceof or2) {
            throw ((or2) C).a;
        }
        return vld.a(C);
    }
}
