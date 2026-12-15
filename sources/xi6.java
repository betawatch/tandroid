// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xi6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oj6 b;

    public /* synthetic */ xi6(oj6 oj6Var, byte b) {
        this.a = b;
        this.b = oj6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        oj6 oj6Var = this.b;
        switch (b) {
            case 0:
                oj6Var.v0();
                break;
            case 1:
                cq5 cq5Var = oj6Var.G;
                if (cq5Var != null) {
                    oj6Var.F.h(cq5Var);
                    oj6Var.G = null;
                    break;
                }
                break;
            case 2:
                oj6Var.y0();
                break;
            case 3:
                oj6Var.getLocationController().o(0, oj6Var.m0, true);
                oj6Var.y = false;
                break;
            case 4:
                t65 t65Var = oj6Var.F;
                if (t65Var != null) {
                    t65Var.n(bm.M(70.0f), 0, bm.M(70.0f), oj6Var.p0());
                }
                if (!oj6Var.O.getRadiusSet()) {
                    double d = oj6Var.M;
                    rq4 rq4Var = oj6Var.L;
                    if (d > 0.0d) {
                        rq4Var.F(d);
                    } else if (rq4Var != null) {
                        rq4Var.D();
                        oj6Var.L = null;
                    }
                }
                oj6Var.O = null;
                break;
            case 5:
                oj6Var.E0();
                break;
            case 6:
                oj6Var.E0();
                break;
            default:
                bm.f3(new xi6(oj6Var, b2));
                break;
        }
    }
}
