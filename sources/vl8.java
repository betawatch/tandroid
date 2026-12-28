// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vl8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zl8 b;

    public /* synthetic */ vl8(zl8 zl8Var, byte b) {
        this.a = b;
        this.b = zl8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zl8 zl8Var = this.b;
        switch (b) {
            case 0:
                zl8Var.c();
                break;
            default:
                zl8Var.e();
                break;
        }
    }
}
