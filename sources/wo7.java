// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wo7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cp7 b;

    public /* synthetic */ wo7(cp7 cp7Var, byte b) {
        this.a = b;
        this.b = cp7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cp7 cp7Var = this.b;
        switch (b) {
            case 0:
                cp7Var.dismiss();
                break;
            case 1:
                cp7Var.X0(true, false);
                break;
            default:
                cp7Var.X0(true, false);
                break;
        }
    }
}
