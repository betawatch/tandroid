// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class z2c extends j3a implements Runnable {
    public final long f;

    public z2c(long j, qz2 qz2Var) {
        super(qz2Var, qz2Var.getContext());
        this.f = j;
    }

    @Override // c2, i26
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        mte.b(this.d);
        i(new y2c("Timed out waiting for " + this.f + " ms", this));
    }
}
