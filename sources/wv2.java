// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wv2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iw2 b;

    public /* synthetic */ wv2(iw2 iw2Var, byte b) {
        this.a = b;
        this.b = iw2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iw2 iw2Var = this.b;
        switch (b) {
            case 0:
                iw2Var.e0();
                break;
            case 1:
                if (iw2Var.K) {
                    iw2Var.d.d.requestFocus();
                    bm.H3(iw2Var.d.d);
                    break;
                }
                break;
            default:
                iw2Var.presentFragment(kw1.ga(iw2Var.I), true);
                break;
        }
    }
}
