// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
