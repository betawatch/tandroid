// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pi6 b;

    public /* synthetic */ yh6(pi6 pi6Var, byte b) {
        this.a = b;
        this.b = pi6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        pi6 pi6Var = this.b;
        switch (b) {
            case 0:
                pi6Var.v0();
                break;
            case 1:
                ep5 ep5Var = pi6Var.G;
                if (ep5Var != null) {
                    pi6Var.F.h(ep5Var);
                    pi6Var.G = null;
                    break;
                }
                break;
            case 2:
                pi6Var.y0();
                break;
            case 3:
                pi6Var.getLocationController().o(0, pi6Var.m0, true);
                pi6Var.y = false;
                break;
            case 4:
                a65 a65Var = pi6Var.F;
                if (a65Var != null) {
                    a65Var.n(am.M(70.0f), 0, am.M(70.0f), pi6Var.p0());
                }
                if (!pi6Var.O.getRadiusSet()) {
                    double d = pi6Var.M;
                    bq4 bq4Var = pi6Var.L;
                    if (d > 0.0d) {
                        bq4Var.J(d);
                    } else if (bq4Var != null) {
                        bq4Var.E();
                        pi6Var.L = null;
                    }
                }
                pi6Var.O = null;
                break;
            case 5:
                pi6Var.E0();
                break;
            case 6:
                pi6Var.E0();
                break;
            default:
                am.f3(new yh6(pi6Var, b2));
                break;
        }
    }
}
