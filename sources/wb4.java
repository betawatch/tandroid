// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class wb4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dc4 b;
    public final /* synthetic */ cc4 c;

    public /* synthetic */ wb4(dc4 dc4Var, cc4 cc4Var, byte b) {
        this.a = b;
        this.b = dc4Var;
        this.c = cc4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cc4 cc4Var = this.c;
        dc4 dc4Var = this.b;
        switch (b) {
            case 0:
                dc4Var.k(cc4Var, null);
                cc4Var.f.freeResources();
                break;
            default:
                cc4Var.l = null;
                dc4Var.H0.remove(cc4Var);
                cc4Var.k = true;
                break;
        }
    }
}
