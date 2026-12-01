// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class wd3 extends v64 {
    public static final wd3 d;
    public xy2 c;

    static {
        int i = cpb.c;
        int i2 = cpb.d;
        long j = cpb.e;
        String str = cpb.a;
        wd3 wd3Var = new wd3();
        wd3Var.c = new xy2(i, j, str, i2);
        d = wd3Var;
    }

    @Override // ty2
    public final void c(qy2 qy2Var, Runnable runnable) {
        this.c.b(runnable, false);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // ty2
    public final String toString() {
        return "Dispatchers.Default";
    }
}
