// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yo0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bp0 b;

    public /* synthetic */ yo0(bp0 bp0Var, byte b) {
        this.a = b;
        this.b = bp0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bp0 bp0Var = this.b;
        switch (b) {
            case 0:
                bp0Var.dismiss();
                break;
            default:
                bp0Var.onBackPressed();
                break;
        }
    }
}
