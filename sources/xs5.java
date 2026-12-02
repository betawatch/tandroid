// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
