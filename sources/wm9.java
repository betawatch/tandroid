// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wm9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nn9 b;

    public /* synthetic */ wm9(nn9 nn9Var, byte b) {
        this.a = b;
        this.b = nn9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nn9 nn9Var = this.b;
        switch (b) {
            case 0:
                nn9Var.G0();
                break;
            case 1:
                if (nn9Var.L0 != 0) {
                    nn9Var.b0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                if (nn9Var.L0 != 1) {
                    nn9Var.i0.setVisibility(8);
                    break;
                }
                break;
            case 3:
                if (nn9Var.L0 != 2) {
                    nn9Var.w0.setVisibility(8);
                    break;
                }
                break;
            case 4:
                nn9Var.n0();
                break;
            case 5:
                nn9Var.w0(2147483646, 0, true);
                eb7 eb7Var = nn9Var.P0;
                if (eb7Var != null) {
                    eb7Var.f(false);
                    nn9Var.P0 = null;
                    break;
                }
                break;
            default:
                nn9Var.w0(0, 0, false);
                eb7 eb7Var2 = nn9Var.P0;
                if (eb7Var2 != null) {
                    eb7Var2.f(true);
                    nn9Var.P0 = null;
                    break;
                }
                break;
        }
    }
}
