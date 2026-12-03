// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vp3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dq3 b;

    public /* synthetic */ vp3(dq3 dq3Var, byte b) {
        this.a = b;
        this.b = dq3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dq3 dq3Var = this.b;
        switch (b) {
            case 0:
                dq3Var.h = true;
                dq3Var.d(null);
                break;
            case 1:
                dq3Var.d(null);
                break;
            case 2:
                dq3Var.d(null);
                break;
            default:
                dq3Var.f(2, "I recorded it this morning on my way to the office.");
                break;
        }
    }
}
