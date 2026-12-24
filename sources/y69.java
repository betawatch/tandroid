// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class y69 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e79 b;

    public /* synthetic */ y69(e79 e79Var, byte b) {
        this.a = b;
        this.b = e79Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e79 e79Var = this.b;
        switch (b) {
            case 0:
                e79Var.e0 = true;
                break;
            case 1:
                e79Var.x();
                break;
            default:
                if (!e79Var.k0) {
                    g17 g17Var = e79Var.J;
                    g17Var.getClass();
                    g17Var.f(e79Var);
                    break;
                }
                break;
        }
    }
}
