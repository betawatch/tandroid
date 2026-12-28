// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yf5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zf5 b;

    public /* synthetic */ yf5(zf5 zf5Var, byte b) {
        this.a = b;
        this.b = zf5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zf5 zf5Var = this.b;
        switch (b) {
            case 0:
                ub ubVar = zf5Var.b;
                if (ubVar != null) {
                    ubVar.setVisibility(0);
                }
                nm.i3(new yf5(zf5Var, (byte) 2), 16L);
                break;
            case 1:
                ub ubVar2 = zf5Var.b;
                if (ubVar2 != null) {
                    ubVar2.setVisibility(4);
                    break;
                }
                break;
            default:
                zf5Var.b();
                break;
        }
    }
}
