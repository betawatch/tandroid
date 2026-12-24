// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class ye4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ df4 b;

    public /* synthetic */ ye4(df4 df4Var, byte b) {
        this.a = b;
        this.b = df4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        df4 df4Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = df4Var.l;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                Runnable runnable2 = df4Var.l;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
