// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class vd2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ be2 b;

    public /* synthetic */ vd2(be2 be2Var, byte b) {
        this.a = b;
        this.b = be2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        be2 be2Var = this.b;
        switch (b) {
            case 0:
                op7.f(be2Var.C.a).k(op7.v2, Long.valueOf(be2Var.c), Long.valueOf(be2Var.b.id), Boolean.FALSE);
                break;
            case 1:
                be2Var.E = false;
                be2Var.d();
                op7.f(be2Var.C.a).k(op7.B2, new Object[0]);
                break;
            case 2:
            default:
                be2Var.e();
                break;
        }
    }
}
