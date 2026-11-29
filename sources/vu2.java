// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vu2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hv2 b;

    public /* synthetic */ vu2(hv2 hv2Var, byte b) {
        this.a = b;
        this.b = hv2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hv2 hv2Var = this.b;
        switch (b) {
            case 0:
                hv2Var.e0();
                break;
            case 1:
                if (hv2Var.K) {
                    hv2Var.d.d.requestFocus();
                    hm.E3(hv2Var.d.d);
                    break;
                }
                break;
            default:
                hv2Var.presentFragment(zv1.ha(hv2Var.I), true);
                break;
        }
    }
}
