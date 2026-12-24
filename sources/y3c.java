// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class y3c {
    public static final ThreadLocal a = new ThreadLocal();

    public static v74 a() {
        ThreadLocal threadLocal = a;
        v74 v74Var = (v74) threadLocal.get();
        if (v74Var != null) {
            return v74Var;
        }
        zl0 zl0Var = new zl0(Thread.currentThread());
        threadLocal.set(zl0Var);
        return zl0Var;
    }
}
