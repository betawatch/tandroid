// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qi6 b;

    public /* synthetic */ zh6(qi6 qi6Var, byte b) {
        this.a = b;
        this.b = qi6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        qi6 qi6Var = this.b;
        switch (b) {
            case 0:
                qi6Var.u0();
                break;
            case 1:
                fp5 fp5Var = qi6Var.G;
                if (fp5Var != null) {
                    qi6Var.F.h(fp5Var);
                    qi6Var.G = null;
                    break;
                }
                break;
            case 2:
                qi6Var.x0();
                break;
            case 3:
                qi6Var.getLocationController().o(0, qi6Var.m0, true);
                qi6Var.y = false;
                break;
            case 4:
                a65 a65Var = qi6Var.F;
                if (a65Var != null) {
                    a65Var.n(bm.M(70.0f), 0, bm.M(70.0f), qi6Var.o0());
                }
                if (!qi6Var.O.getRadiusSet()) {
                    double d = qi6Var.M;
                    dq4 dq4Var = qi6Var.L;
                    if (d > 0.0d) {
                        dq4Var.F(d);
                    } else if (dq4Var != null) {
                        dq4Var.B();
                        qi6Var.L = null;
                    }
                }
                qi6Var.O = null;
                break;
            case 5:
                qi6Var.D0();
                break;
            case 6:
                qi6Var.D0();
                break;
            default:
                bm.f3(new zh6(qi6Var, b2));
                break;
        }
    }
}
