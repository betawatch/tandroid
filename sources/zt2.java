// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zt2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mu2 b;

    public /* synthetic */ zt2(mu2 mu2Var, byte b) {
        this.a = b;
        this.b = mu2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mu2 mu2Var = this.b;
        switch (b) {
            case 0:
                mu2Var.d0();
                break;
            case 1:
                if (mu2Var.K) {
                    mu2Var.d.d.requestFocus();
                    hl.F3(mu2Var.d.d);
                    break;
                }
                break;
            default:
                mu2Var.presentFragment(cv1.fa(mu2Var.I), true);
                break;
        }
    }
}
