// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class yd3 extends s64 {
    public static final yd3 d;
    public zy2 c;

    static {
        int i = anb.c;
        int i2 = anb.d;
        long j = anb.e;
        String str = anb.a;
        yd3 yd3Var = new yd3();
        yd3Var.c = new zy2(i, j, str, i2);
        d = yd3Var;
    }

    @Override // vy2
    public final void c(sy2 sy2Var, Runnable runnable) {
        this.c.b(runnable, false);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // vy2
    public final String toString() {
        return "Dispatchers.Default";
    }
}
