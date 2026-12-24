// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
