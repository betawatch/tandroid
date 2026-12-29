// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class y25 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g35 b;

    public /* synthetic */ y25(g35 g35Var, byte b) {
        this.a = b;
        this.b = g35Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g35 g35Var = this.b;
        switch (b) {
            case 0:
                j4g j4gVar = g35Var.q1;
                ub2 ub2Var = g35Var.p1;
                if (ub2Var != null) {
                    ub2Var.d();
                }
                e35 e35Var = g35Var.B1;
                if (e35Var != null) {
                    e35Var.setTranslationY(-j4gVar.d());
                }
                vo voVar = g35Var.v1;
                if (voVar != null) {
                    voVar.setTranslationY(-j4gVar.d());
                }
                g35Var.z0();
                break;
            case 1:
                g35Var.B1.performClick();
                break;
            case 2:
                g35Var.r1.v1();
                break;
            default:
                g35Var.dismiss();
                break;
        }
    }
}
