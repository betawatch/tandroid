// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class zwb {
    public static final ThreadLocal a = new ThreadLocal();

    public static a74 a() {
        ThreadLocal threadLocal = a;
        a74 a74Var = (a74) threadLocal.get();
        if (a74Var != null) {
            return a74Var;
        }
        nl0 nl0Var = new nl0(Thread.currentThread());
        threadLocal.set(nl0Var);
        return nl0Var;
    }
}
