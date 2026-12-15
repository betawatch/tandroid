// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w15 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d25 b;

    public /* synthetic */ w15(d25 d25Var, byte b) {
        this.a = b;
        this.b = d25Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d25 d25Var = this.b;
        switch (b) {
            case 0:
                zdd zddVar = d25Var.m1;
                ac2 ac2Var = d25Var.l1;
                if (ac2Var != null) {
                    ac2Var.d();
                }
                b25 b25Var = d25Var.x1;
                if (b25Var != null) {
                    b25Var.setTranslationY(-zddVar.d());
                }
                jo joVar = d25Var.r1;
                if (joVar != null) {
                    joVar.setTranslationY(-zddVar.d());
                }
                d25Var.y0();
                break;
            case 1:
                d25Var.x1.performClick();
                break;
            case 2:
                d25Var.n1.o1();
                break;
            default:
                d25Var.dismiss();
                break;
        }
    }
}
