// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class wd3 extends u64 {
    public static final wd3 d;
    public xy2 c;

    static {
        int i = dpb.c;
        int i2 = dpb.d;
        long j = dpb.e;
        String str = dpb.a;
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
