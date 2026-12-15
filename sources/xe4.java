// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class xe4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ef4 b;
    public final /* synthetic */ df4 c;

    public /* synthetic */ xe4(ef4 ef4Var, df4 df4Var, byte b) {
        this.a = b;
        this.b = ef4Var;
        this.c = df4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        df4 df4Var = this.c;
        ef4 ef4Var = this.b;
        switch (b) {
            case 0:
                ef4Var.k(df4Var, null);
                df4Var.f.freeResources();
                break;
            default:
                df4Var.l = null;
                ef4Var.H0.remove(df4Var);
                df4Var.k = true;
                break;
        }
    }
}
