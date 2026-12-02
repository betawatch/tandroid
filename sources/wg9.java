// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wg9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ii9 b;

    public /* synthetic */ wg9(ii9 ii9Var, byte b) {
        this.a = b;
        this.b = ii9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ii9 ii9Var = this.b;
        switch (b) {
            case 0:
                zh9 zh9Var = ii9Var.e;
                if (zh9Var != null) {
                    zh9Var.s(ii9Var.K);
                    break;
                }
                break;
            case 1:
                ii9Var.e.t(yh9.a);
                break;
            case 2:
                ii9Var.e.t(yh9.b);
                break;
            default:
                ii9Var.e.t(yh9.c);
                break;
        }
    }
}
