// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wj9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nk9 b;

    public /* synthetic */ wj9(nk9 nk9Var, byte b) {
        this.a = b;
        this.b = nk9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nk9 nk9Var = this.b;
        switch (b) {
            case 0:
                nk9Var.F0();
                break;
            case 1:
                if (nk9Var.L0 != 0) {
                    nk9Var.b0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                if (nk9Var.L0 != 1) {
                    nk9Var.i0.setVisibility(8);
                    break;
                }
                break;
            case 3:
                if (nk9Var.L0 != 2) {
                    nk9Var.w0.setVisibility(8);
                    break;
                }
                break;
            case 4:
                nk9Var.m0();
                break;
            case 5:
                nk9Var.v0(2147483646, 0, true);
                z87 z87Var = nk9Var.P0;
                if (z87Var != null) {
                    z87Var.f(false);
                    nk9Var.P0 = null;
                    break;
                }
                break;
            default:
                nk9Var.v0(0, 0, false);
                z87 z87Var2 = nk9Var.P0;
                if (z87Var2 != null) {
                    z87Var2.f(true);
                    nk9Var.P0 = null;
                    break;
                }
                break;
        }
    }
}
