// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wt8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zt8 b;

    public /* synthetic */ wt8(zt8 zt8Var, byte b) {
        this.a = b;
        this.b = zt8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zt8 zt8Var = this.b;
        switch (b) {
            case 0:
                zt8Var.a(true);
                break;
            default:
                zt8Var.d();
                break;
        }
    }
}
