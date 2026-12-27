// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y65 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g75 b;

    public /* synthetic */ y65(g75 g75Var, byte b) {
        this.a = b;
        this.b = g75Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g75 g75Var = this.b;
        switch (b) {
            case 0:
                eaf eafVar = g75Var.q1;
                wd2 wd2Var = g75Var.p1;
                if (wd2Var != null) {
                    wd2Var.d();
                }
                e75 e75Var = g75Var.B1;
                if (e75Var != null) {
                    e75Var.setTranslationY(-eafVar.d());
                }
                ip ipVar = g75Var.v1;
                if (ipVar != null) {
                    ipVar.setTranslationY(-eafVar.d());
                }
                g75Var.z0();
                break;
            case 1:
                g75Var.B1.performClick();
                break;
            case 2:
                g75Var.r1.v1();
                break;
            default:
                g75Var.dismiss();
                break;
        }
    }
}
