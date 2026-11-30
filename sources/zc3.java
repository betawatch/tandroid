// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class zc3 extends x54 {
    public static final zc3 d;
    public cy2 c;

    static {
        int i = omb.c;
        int i2 = omb.d;
        long j = omb.e;
        String str = omb.a;
        zc3 zc3Var = new zc3();
        zc3Var.c = new cy2(i, j, str, i2);
        d = zc3Var;
    }

    @Override // yx2
    public final void c(vx2 vx2Var, Runnable runnable) {
        this.c.b(runnable, false);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // yx2
    public final String toString() {
        return "Dispatchers.Default";
    }
}
