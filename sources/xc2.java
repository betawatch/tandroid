// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class xc2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dd2 b;

    public /* synthetic */ xc2(dd2 dd2Var, byte b) {
        this.a = b;
        this.b = dd2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dd2 dd2Var = this.b;
        switch (b) {
            case 0:
                ep7.f(dd2Var.C.a).k(ep7.w2, Long.valueOf(dd2Var.c), Long.valueOf(dd2Var.b.id), Boolean.FALSE);
                break;
            case 1:
                dd2Var.E = false;
                dd2Var.d();
                ep7.f(dd2Var.C.a).k(ep7.C2, new Object[0]);
                break;
            case 2:
            default:
                dd2Var.e();
                break;
        }
    }
}
