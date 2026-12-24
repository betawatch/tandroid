// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zp7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gq7 b;

    public /* synthetic */ zp7(gq7 gq7Var, byte b) {
        this.a = b;
        this.b = gq7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gq7 gq7Var = this.b;
        switch (b) {
            case 0:
                gq7Var.dismiss();
                break;
            case 1:
                gq7Var.X0(true, false);
                break;
            default:
                gq7Var.X0(true, false);
                break;
        }
    }
}
