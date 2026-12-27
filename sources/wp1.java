// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wp1 implements fs7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx1 b;

    public /* synthetic */ wp1(qx1 qx1Var, byte b) {
        this.a = b;
        this.b = qx1Var;
    }

    @Override // fs7
    public final void a(int i) {
        byte b = this.a;
        qx1 qx1Var = this.b;
        switch (b) {
            case 0:
                if (qx1Var.getParentActivity() != null && qx1Var.fragmentView != null && i > 0) {
                    w51.b0(qx1Var).m(v51.r, i, 0, 0, qx1Var.Na).j();
                    break;
                }
                break;
            case 1:
                qx1 qx1Var2 = this.b;
                if (i != 0) {
                    qx1Var2.l(i, 0, false, 0, true, 0);
                    break;
                } else {
                    qx1Var2.J6 = false;
                    qx1Var2.ha();
                    break;
                }
            default:
                if (i != 0) {
                    qx1Var.finishFragment();
                    break;
                } else {
                    qx1Var.Sd(true);
                    break;
                }
        }
    }
}
