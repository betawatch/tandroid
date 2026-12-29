// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class vj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lk6 b;

    public /* synthetic */ vj6(lk6 lk6Var, byte b) {
        this.a = b;
        this.b = lk6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        lk6 lk6Var = this.b;
        switch (b) {
            case 0:
                lk6Var.C0();
                break;
            case 1:
                hq5 hq5Var = lk6Var.J;
                if (hq5Var != null) {
                    lk6Var.I.h(hq5Var);
                    lk6Var.J = null;
                    break;
                }
                break;
            case 2:
                lk6Var.F0();
                break;
            case 3:
                lk6Var.getLocationController().o(0, lk6Var.p0, true);
                lk6Var.y = false;
                break;
            case 4:
                k85 k85Var = lk6Var.I;
                if (k85Var != null) {
                    k85Var.n(nm.M(70.0f), 0, nm.M(70.0f), lk6Var.w0());
                }
                if (!lk6Var.R.getRadiusSet()) {
                    double d = lk6Var.P;
                    ey3 ey3Var = lk6Var.O;
                    if (d > 0.0d) {
                        ey3Var.I(d);
                    } else if (ey3Var != null) {
                        ey3Var.B();
                        lk6Var.O = null;
                    }
                }
                lk6Var.R = null;
                break;
            case 5:
                lk6Var.L0();
                break;
            case 6:
                lk6Var.L0();
                break;
            default:
                nm.h3(new vj6(lk6Var, b2));
                break;
        }
    }
}
