// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ze4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gf4 b;
    public final /* synthetic */ ff4 c;

    public /* synthetic */ ze4(gf4 gf4Var, ff4 ff4Var, byte b) {
        this.a = b;
        this.b = gf4Var;
        this.c = ff4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ff4 ff4Var = this.c;
        gf4 gf4Var = this.b;
        switch (b) {
            case 0:
                gf4Var.k(ff4Var, null);
                ff4Var.f.freeResources();
                break;
            default:
                ff4Var.l = null;
                gf4Var.H0.remove(ff4Var);
                ff4Var.k = true;
                break;
        }
    }
}
