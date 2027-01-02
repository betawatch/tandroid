// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vze extends cu9 implements Runnable {
    public final long f;

    public vze(long j, iw2 iw2Var) {
        super(iw2Var, iw2Var.getContext());
        this.f = j;
    }

    @Override // b2, jx5
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        ath.b(this.d);
        i(new uze("Timed out waiting for " + this.f + " ms", this));
    }
}
