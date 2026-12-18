// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yo0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cp0 b;

    public /* synthetic */ yo0(cp0 cp0Var, byte b) {
        this.a = b;
        this.b = cp0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cp0 cp0Var = this.b;
        switch (b) {
            case 0:
                cp0Var.dismiss();
                break;
            default:
                cp0Var.onBackPressed();
                break;
        }
    }
}
