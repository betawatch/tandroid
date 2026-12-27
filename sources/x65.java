// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x65 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f75 b;

    public /* synthetic */ x65(f75 f75Var, byte b) {
        this.a = b;
        this.b = f75Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f75 f75Var = this.b;
        switch (b) {
            case 0:
                p8f p8fVar = f75Var.q1;
                vd2 vd2Var = f75Var.p1;
                if (vd2Var != null) {
                    vd2Var.d();
                }
                d75 d75Var = f75Var.B1;
                if (d75Var != null) {
                    d75Var.setTranslationY(-p8fVar.d());
                }
                ip ipVar = f75Var.v1;
                if (ipVar != null) {
                    ipVar.setTranslationY(-p8fVar.d());
                }
                f75Var.z0();
                break;
            case 1:
                f75Var.B1.performClick();
                break;
            case 2:
                f75Var.r1.v1();
                break;
            default:
                f75Var.dismiss();
                break;
        }
    }
}
