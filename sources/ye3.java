// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ye3 extends w74 {
    public static final ye3 d;
    public xz2 c;

    static {
        int i = hsb.c;
        int i2 = hsb.d;
        long j = hsb.e;
        String str = hsb.a;
        ye3 ye3Var = new ye3();
        ye3Var.c = new xz2(i, j, str, i2);
        d = ye3Var;
    }

    @Override // tz2
    public final void c(qz2 qz2Var, Runnable runnable) {
        this.c.b(runnable, false);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // tz2
    public final String toString() {
        return "Dispatchers.Default";
    }
}
