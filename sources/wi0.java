// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class wi0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yi0 b;

    public /* synthetic */ wi0(yi0 yi0Var, byte b) {
        this.a = b;
        this.b = yi0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yi0 yi0Var = this.b;
        switch (b) {
            case 0:
                yi0Var.a(null, false);
                break;
            default:
                yi0Var.b(true);
                break;
        }
    }
}
