// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a15 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ y05(a15 a15Var, boolean z, byte b) {
        this.a = b;
        this.b = a15Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        a15 a15Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    a15Var.H.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    a15Var.w.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
