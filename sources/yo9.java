// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yo9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pp9 b;

    public /* synthetic */ yo9(pp9 pp9Var, byte b) {
        this.a = b;
        this.b = pp9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pp9 pp9Var = this.b;
        switch (b) {
            case 0:
                pp9Var.H0();
                break;
            case 1:
                if (pp9Var.L0 != 0) {
                    pp9Var.b0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                if (pp9Var.L0 != 1) {
                    pp9Var.i0.setVisibility(8);
                    break;
                }
                break;
            case 3:
                if (pp9Var.L0 != 2) {
                    pp9Var.w0.setVisibility(8);
                    break;
                }
                break;
            case 4:
                pp9Var.o0();
                break;
            case 5:
                pp9Var.x0(2147483646, 0, true);
                yc7 yc7Var = pp9Var.P0;
                if (yc7Var != null) {
                    yc7Var.f(false);
                    pp9Var.P0 = null;
                    break;
                }
                break;
            default:
                pp9Var.x0(0, 0, false);
                yc7 yc7Var2 = pp9Var.P0;
                if (yc7Var2 != null) {
                    yc7Var2.f(true);
                    pp9Var.P0 = null;
                    break;
                }
                break;
        }
    }
}
