// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ve3 extends t74 {
    public static final ve3 d;
    public vz2 c;

    static {
        int i = qrb.c;
        int i2 = qrb.d;
        long j = qrb.e;
        String str = qrb.a;
        ve3 ve3Var = new ve3();
        ve3Var.c = new vz2(i, j, str, i2);
        d = ve3Var;
    }

    @Override // rz2
    public final void c(oz2 oz2Var, Runnable runnable) {
        this.c.b(runnable, false);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // rz2
    public final String toString() {
        return "Dispatchers.Default";
    }
}
