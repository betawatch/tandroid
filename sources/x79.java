// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x79 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gp0 b;
    public final /* synthetic */ n79 c;

    public /* synthetic */ x79(gp0 gp0Var, n79 n79Var, byte b) {
        this.a = b;
        this.b = gp0Var;
        this.c = n79Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n79 n79Var = this.c;
        gp0 gp0Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new x79(gp0Var, n79Var, (byte) 1));
                break;
            default:
                gp0Var.removeView(n79Var);
                break;
        }
    }
}
