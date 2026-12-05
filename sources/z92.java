// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ha2 b;

    public /* synthetic */ z92(ha2 ha2Var, byte b) {
        this.a = b;
        this.b = ha2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ha2 ha2Var = this.b;
        switch (b) {
            case 0:
                ha2Var.h.requestFocus();
                break;
            case 1:
                ha2Var.h.setFocusableInTouchMode(true);
                break;
            case 2:
                ha2Var.finishFragment();
                break;
            case 3:
                if (ha2Var.Q && !ha2Var.P) {
                    ha2Var.P = true;
                    rt7.e().k(101, 512);
                    ha2Var.c.setVisibility(0);
                    ha2Var.c.setLayerType(2, null);
                    ha2Var.j0(ha2Var.R.e);
                    ha2Var.R.a(true, true);
                    break;
                }
                break;
            case 4:
                l11.u(ha2Var.getParentActivity(), "https://t.me/stickers");
                break;
            case 5:
                l11.u(ha2Var.getParentActivity(), ag6.M0(2131752373, null));
                break;
            default:
                ha2Var.e0(false);
                break;
        }
    }
}
