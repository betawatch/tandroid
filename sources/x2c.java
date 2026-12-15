// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class x2c extends h3a implements Runnable {
    public final long f;

    public x2c(long j, qz2 qz2Var) {
        super(qz2Var, qz2Var.getContext());
        this.f = j;
    }

    @Override // c2, g26
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        kte.b(this.d);
        i(new w2c("Timed out waiting for " + this.f + " ms", this));
    }
}
