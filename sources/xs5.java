// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xs5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ at5 b;

    public /* synthetic */ xs5(at5 at5Var, byte b) {
        this.a = b;
        this.b = at5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        at5 at5Var = this.b;
        switch (b) {
            case 0:
                h11 h11Var = at5Var.A;
                if (h11Var != null) {
                    at5Var.a.g(h11Var);
                    at5Var.A = null;
                    break;
                }
                break;
            default:
                at5Var.a(null, true, null);
                break;
        }
    }
}
