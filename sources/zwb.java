// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class zwb {
    public static final ThreadLocal a = new ThreadLocal();

    public static b74 a() {
        ThreadLocal threadLocal = a;
        b74 b74Var = (b74) threadLocal.get();
        if (b74Var != null) {
            return b74Var;
        }
        ol0 ol0Var = new ol0(Thread.currentThread());
        threadLocal.set(ol0Var);
        return ol0Var;
    }
}
