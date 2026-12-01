// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ys5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bt5 b;

    public /* synthetic */ ys5(bt5 bt5Var, byte b) {
        this.a = b;
        this.b = bt5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bt5 bt5Var = this.b;
        switch (b) {
            case 0:
                h11 h11Var = bt5Var.A;
                if (h11Var != null) {
                    bt5Var.a.g(h11Var);
                    bt5Var.A = null;
                    break;
                }
                break;
            default:
                bt5Var.a(null, true, null);
                break;
        }
    }
}
