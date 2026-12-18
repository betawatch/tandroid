// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class x55 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e65 b;

    public /* synthetic */ x55(e65 e65Var, byte b) {
        this.a = b;
        this.b = e65Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e65 e65Var = this.b;
        switch (b) {
            case 0:
                kod kodVar = e65Var.p1;
                dd2 dd2Var = e65Var.o1;
                if (dd2Var != null) {
                    dd2Var.d();
                }
                c65 c65Var = e65Var.A1;
                if (c65Var != null) {
                    c65Var.setTranslationY(-kodVar.d());
                }
                ko koVar = e65Var.u1;
                if (koVar != null) {
                    koVar.setTranslationY(-kodVar.d());
                }
                e65Var.x0();
                break;
            case 1:
                e65Var.A1.performClick();
                break;
            case 2:
                e65Var.q1.r1();
                break;
            default:
                e65Var.dismiss();
                break;
        }
    }
}
