// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class wyd {
    public static final Object a(sy2 sy2Var, Object obj, Object obj2, kt4 kt4Var, fy2 fy2Var) {
        Object c = lld.c(sy2Var, obj2);
        try {
            cta ctaVar = new cta(fy2Var, sy2Var);
            tac.a(2, kt4Var);
            Object invoke = kt4Var.invoke(obj, ctaVar);
            lld.a(sy2Var, c);
            if (invoke == bz2.a) {
                fy2Var.getClass();
            }
            return invoke;
        } catch (Throwable th) {
            lld.a(sy2Var, c);
            throw th;
        }
    }
}
