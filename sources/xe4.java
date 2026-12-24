// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
                ef4Var.I0.remove(df4Var);
                df4Var.k = true;
                break;
        }
    }
}
