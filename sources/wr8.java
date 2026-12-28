// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wr8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zr8 b;

    public /* synthetic */ wr8(zr8 zr8Var, byte b) {
        this.a = b;
        this.b = zr8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zr8 zr8Var = this.b;
        switch (b) {
            case 0:
                zr8Var.a(true);
                break;
            default:
                zr8Var.d();
                break;
        }
    }
}
