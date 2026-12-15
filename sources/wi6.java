// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wi6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nj6 b;

    public /* synthetic */ wi6(nj6 nj6Var, byte b) {
        this.a = b;
        this.b = nj6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        nj6 nj6Var = this.b;
        switch (b) {
            case 0:
                nj6Var.v0();
                break;
            case 1:
                bq5 bq5Var = nj6Var.G;
                if (bq5Var != null) {
                    nj6Var.F.h(bq5Var);
                    nj6Var.G = null;
                    break;
                }
                break;
            case 2:
                nj6Var.y0();
                break;
            case 3:
                nj6Var.getLocationController().o(0, nj6Var.m0, true);
                nj6Var.y = false;
                break;
            case 4:
                s65 s65Var = nj6Var.F;
                if (s65Var != null) {
                    s65Var.n(bm.M(70.0f), 0, bm.M(70.0f), nj6Var.p0());
                }
                if (!nj6Var.O.getRadiusSet()) {
                    double d = nj6Var.M;
                    qq4 qq4Var = nj6Var.L;
                    if (d > 0.0d) {
                        qq4Var.E(d);
                    } else if (qq4Var != null) {
                        qq4Var.B();
                        nj6Var.L = null;
                    }
                }
                nj6Var.O = null;
                break;
            case 5:
                nj6Var.E0();
                break;
            case 6:
                nj6Var.E0();
                break;
            default:
                bm.f3(new wi6(nj6Var, b2));
                break;
        }
    }
}
