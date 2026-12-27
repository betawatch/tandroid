// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xp1 implements ts7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rx1 b;

    public /* synthetic */ xp1(rx1 rx1Var, byte b) {
        this.a = b;
        this.b = rx1Var;
    }

    @Override // ts7
    public final void a(int i) {
        byte b = this.a;
        rx1 rx1Var = this.b;
        switch (b) {
            case 0:
                if (rx1Var.getParentActivity() != null && rx1Var.fragmentView != null && i > 0) {
                    x51.b0(rx1Var).m(w51.r, i, 0, 0, rx1Var.Na).j();
                    break;
                }
                break;
            case 1:
                rx1 rx1Var2 = this.b;
                if (i != 0) {
                    rx1Var2.l(i, 0, false, 0, true, 0);
                    break;
                } else {
                    rx1Var2.J6 = false;
                    rx1Var2.ha();
                    break;
                }
            default:
                if (i != 0) {
                    rx1Var.finishFragment();
                    break;
                } else {
                    rx1Var.Sd(true);
                    break;
                }
        }
    }
}
