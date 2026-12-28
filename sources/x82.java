// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class x82 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ px3 b;

    public /* synthetic */ x82(px3 px3Var, byte b) {
        this.a = b;
        this.b = px3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        px3 px3Var = this.b;
        switch (b) {
            case 0:
                ox3 ox3Var = px3Var.d;
                ox3Var.requestFocus();
                nm.J3(ox3Var);
                break;
            default:
                nm.x1(px3Var.d);
                break;
        }
    }
}
