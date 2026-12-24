// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class z9e {
    public static final Object a(a03 a03Var, Object obj, Object obj2, ow4 ow4Var, nz2 nz2Var) {
        Object c = qwd.c(a03Var, obj2);
        try {
            x1b x1bVar = new x1b(nz2Var, a03Var);
            nkc.a(2, ow4Var);
            Object invoke = ow4Var.invoke(obj, x1bVar);
            qwd.a(a03Var, c);
            if (invoke == j03.a) {
                nz2Var.getClass();
            }
            return invoke;
        } catch (Throwable th) {
            qwd.a(a03Var, c);
            throw th;
        }
    }
}
