// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                up8 up8Var = (up8) a00Var.g2;
                yd2 yd2Var = up8Var.n;
                if (yd2Var != null && yd2Var.getDelegate() != null) {
                    up8Var.n.getDelegate().D1(up8Var.n, false);
                    break;
                }
                break;
        }
    }
}
