// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class x82 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f92 b;

    public /* synthetic */ x82(f92 f92Var, byte b) {
        this.a = b;
        this.b = f92Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f92 f92Var = this.b;
        switch (b) {
            case 0:
                f92Var.h.requestFocus();
                break;
            case 1:
                f92Var.l0(false);
                break;
            case 2:
                f92Var.h.setFocusableInTouchMode(true);
                break;
            case 3:
                f92Var.finishFragment();
                break;
            case 4:
                if (f92Var.T && !f92Var.S) {
                    f92Var.S = true;
                    ws7.e().k(101, 512);
                    f92Var.c.setVisibility(0);
                    f92Var.c.setLayerType(2, null);
                    f92Var.q0(f92Var.U.e);
                    f92Var.U.a(true, true);
                    break;
                }
                break;
            case 5:
                j4h.u(f92Var.getParentActivity(), "https://t.me/stickers");
                break;
            default:
                j4h.u(f92Var.getParentActivity(), rf6.M0(2131752340, null));
                break;
        }
    }
}
