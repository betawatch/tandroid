// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a00 b;

    public /* synthetic */ vp1(a00 a00Var, byte b) {
        this.a = b;
        this.b = a00Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a00 a00Var = this.b;
        switch (b) {
            case 0:
                bm.H3(a00Var);
                break;
            default:
                rp8 rp8Var = (rp8) a00Var.g2;
                yd2 yd2Var = rp8Var.n;
                if (yd2Var != null && yd2Var.getDelegate() != null) {
                    rp8Var.n.getDelegate().D1(rp8Var.n, false);
                    break;
                }
                break;
        }
    }
}
