// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zh1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ii1 b;

    public /* synthetic */ zh1(ii1 ii1Var, byte b) {
        this.a = b;
        this.b = ii1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ii1 ii1Var = this.b;
        switch (b) {
            case 0:
                ii1Var.l0(true);
                break;
            case 1:
                ii1Var.l0 = true;
                ii1Var.m0();
                break;
            case 2:
                ii1Var.E = null;
                ii1Var.F = null;
                ii1Var.n0 = null;
                ii1Var.o0 = null;
                ii1Var.q0 = null;
                ii1Var.p0 = null;
                ii1Var.r0 = 0.0d;
                ii1Var.i0(false, true);
                ii1Var.f.n(null, null, ii1Var.w, null);
                ii1Var.n.setAnimation(ii1Var.L);
                ii1Var.L.H(0);
                break;
            default:
                ii1Var.l0 = true;
                if (ii1Var.y.length() > 0) {
                    ii1Var.d0(ii1Var.y.getText().toString());
                }
                ii1Var.m0();
                break;
        }
    }
}
