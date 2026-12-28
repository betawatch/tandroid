// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wc6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zc6 b;

    public /* synthetic */ wc6(zc6 zc6Var, byte b) {
        this.a = b;
        this.b = zc6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zc6 zc6Var = this.b;
        switch (b) {
            case 0:
                zc6Var.b();
                break;
            case 1:
                zc6Var.v(new cof(), false);
                break;
            default:
                zc6Var.c();
                break;
        }
    }
}
