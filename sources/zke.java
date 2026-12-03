// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class zke {
    public static final void a(kz2 kz2Var, Throwable th) {
        try {
            mk mkVar = (mk) kz2Var.get(lj5.b);
            if (mkVar != null) {
                mkVar.c(th);
            } else {
                uke.a(kz2Var, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                gre.a(runtimeException, th);
                th = runtimeException;
            }
            uke.a(kz2Var, th);
        }
    }
}
