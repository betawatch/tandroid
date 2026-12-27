// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class zud {
    public static final ThreadLocal a = new ThreadLocal();

    public static ub4 a() {
        ThreadLocal threadLocal = a;
        ub4 ub4Var = (ub4) threadLocal.get();
        if (ub4Var != null) {
            return ub4Var;
        }
        nn0 nn0Var = new nn0(Thread.currentThread());
        threadLocal.set(nn0Var);
        return nn0Var;
    }
}
