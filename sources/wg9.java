// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
