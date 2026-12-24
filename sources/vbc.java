// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class vbc {
    public static final ThreadLocal a = new ThreadLocal();

    public static bc4 a() {
        ThreadLocal threadLocal = a;
        bc4 bc4Var = (bc4) threadLocal.get();
        if (bc4Var != null) {
            return bc4Var;
        }
        rn0 rn0Var = new rn0(Thread.currentThread());
        threadLocal.set(rn0Var);
        return rn0Var;
    }
}
