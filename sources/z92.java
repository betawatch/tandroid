// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
                    ds7.e().k(99, 512);
                    ha2Var.c.setVisibility(0);
                    ha2Var.c.setLayerType(2, null);
                    ha2Var.j0(ha2Var.R.e);
                    ha2Var.R.a(true, true);
                    break;
                }
                break;
            case 4:
                k11.u(ha2Var.getParentActivity(), "https://t.me/stickers");
                break;
            case 5:
                k11.u(ha2Var.getParentActivity(), of6.M0(2131752373, null));
                break;
            default:
                ha2Var.e0(false);
                break;
        }
    }
}
