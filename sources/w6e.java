// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class w6e {
    public static final Object a(d03 d03Var, Object obj, Object obj2, hw4 hw4Var, qz2 qz2Var) {
        Object c = gtd.c(d03Var, obj2);
        try {
            zza zzaVar = new zza(qz2Var, d03Var);
            xhc.a(2, hw4Var);
            Object invoke = hw4Var.invoke(obj, zzaVar);
            gtd.a(d03Var, c);
            if (invoke == m03.a) {
                qz2Var.getClass();
            }
            return invoke;
        } catch (Throwable th) {
            gtd.a(d03Var, c);
            throw th;
        }
    }
}
