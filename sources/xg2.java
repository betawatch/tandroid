// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class xg2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dh2 b;

    public /* synthetic */ xg2(dh2 dh2Var, byte b) {
        this.a = b;
        this.b = dh2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dh2 dh2Var = this.b;
        switch (b) {
            case 0:
                v28.f(dh2Var.C.a).k(v28.x2, Long.valueOf(dh2Var.c), Long.valueOf(dh2Var.b.id), Boolean.FALSE);
                break;
            case 1:
                dh2Var.E = false;
                dh2Var.d();
                v28.f(dh2Var.C.a).k(v28.D2, new Object[0]);
                break;
            case 2:
            default:
                dh2Var.e();
                break;
        }
    }
}
