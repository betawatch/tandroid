// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
