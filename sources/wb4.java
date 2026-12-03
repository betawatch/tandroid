// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wb4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gc4 b;

    public /* synthetic */ wb4(gc4 gc4Var, byte b) {
        this.a = b;
        this.b = gc4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gc4 gc4Var = this.b;
        switch (b) {
            case 0:
                gc4Var.v();
                break;
            default:
                gc4Var.requestLayout();
                break;
        }
    }
}
