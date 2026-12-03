// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class zke {
    public static final void a(jz2 jz2Var, Throwable th) {
        try {
            lk lkVar = (lk) jz2Var.get(jj5.b);
            if (lkVar != null) {
                lkVar.c(th);
            } else {
                uke.a(jz2Var, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                gre.a(runtimeException, th);
                th = runtimeException;
            }
            uke.a(jz2Var, th);
        }
    }
}
