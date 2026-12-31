// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class wqh {
    public static final void a(ux2 ux2Var, Throwable th) {
        try {
            ml mlVar = (ml) ux2Var.get(fk7.b);
            if (mlVar != null) {
                mlVar.d(th);
            } else {
                vqh.a(ux2Var, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                gwh.a(runtimeException, th);
                th = runtimeException;
            }
            vqh.a(ux2Var, th);
        }
    }
}
