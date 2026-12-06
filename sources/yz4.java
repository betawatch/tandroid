// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class yz4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f05 b;

    public /* synthetic */ yz4(f05 f05Var, byte b) {
        this.a = b;
        this.b = f05Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f05 f05Var = this.b;
        switch (b) {
            case 0:
                ibd ibdVar = f05Var.m1;
                tb2 tb2Var = f05Var.l1;
                if (tb2Var != null) {
                    tb2Var.d();
                }
                d05 d05Var = f05Var.x1;
                if (d05Var != null) {
                    d05Var.setTranslationY(-ibdVar.d());
                }
                ao aoVar = f05Var.r1;
                if (aoVar != null) {
                    aoVar.setTranslationY(-ibdVar.d());
                }
                f05Var.y0();
                break;
            case 1:
                f05Var.x1.performClick();
                break;
            case 2:
                f05Var.n1.o1();
                break;
            default:
                f05Var.dismiss();
                break;
        }
    }
}
