// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zs8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ct8 b;

    public /* synthetic */ zs8(ct8 ct8Var, byte b) {
        this.a = b;
        this.b = ct8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ct8 ct8Var = this.b;
        switch (b) {
            case 0:
                ct8Var.invalidate();
                break;
            default:
                sa9 sa9Var = ct8Var.L;
                sa9Var.getAnimatedDrawable().J(0, true, false);
                sa9Var.d();
                break;
        }
    }
}
