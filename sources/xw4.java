// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xw4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ex4 b;

    public /* synthetic */ xw4(ex4 ex4Var, byte b) {
        this.a = b;
        this.b = ex4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ex4 ex4Var = this.b;
        switch (b) {
            case 0:
                s5d s5dVar = ex4Var.q1;
                ga2 ga2Var = ex4Var.p1;
                if (ga2Var != null) {
                    ga2Var.d();
                }
                cx4 cx4Var = ex4Var.B1;
                if (cx4Var != null) {
                    cx4Var.setTranslationY(-s5dVar.d());
                }
                hn hnVar = ex4Var.v1;
                if (hnVar != null) {
                    hnVar.setTranslationY(-s5dVar.d());
                }
                ex4Var.E0();
                break;
            case 1:
                ex4Var.B1.performClick();
                break;
            case 2:
                ex4Var.r1.p1();
                break;
            default:
                ex4Var.dismiss();
                break;
        }
    }
}
