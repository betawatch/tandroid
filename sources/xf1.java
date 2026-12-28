// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xf1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zf1 b;

    public /* synthetic */ xf1(zf1 zf1Var, byte b) {
        this.a = b;
        this.b = zf1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zf1 zf1Var = this.b;
        switch (b) {
            case 0:
                yf1 yf1Var = zf1Var.a;
                if (yf1Var != null) {
                    yf1Var.d.requestFocus();
                    nm.J3(zf1Var.a.d);
                    break;
                }
                break;
            default:
                zf1Var.h0();
                break;
        }
    }
}
