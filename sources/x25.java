// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x25 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f35 b;

    public /* synthetic */ x25(f35 f35Var, byte b) {
        this.a = b;
        this.b = f35Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f35 f35Var = this.b;
        switch (b) {
            case 0:
                o0g o0gVar = f35Var.q1;
                tb2 tb2Var = f35Var.p1;
                if (tb2Var != null) {
                    tb2Var.d();
                }
                d35 d35Var = f35Var.B1;
                if (d35Var != null) {
                    d35Var.setTranslationY(-o0gVar.d());
                }
                vo voVar = f35Var.v1;
                if (voVar != null) {
                    voVar.setTranslationY(-o0gVar.d());
                }
                f35Var.z0();
                break;
            case 1:
                f35Var.B1.performClick();
                break;
            case 2:
                f35Var.r1.v1();
                break;
            default:
                f35Var.dismiss();
                break;
        }
    }
}
