// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y78 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j88 b;

    public /* synthetic */ y78(j88 j88Var, byte b) {
        this.a = b;
        this.b = j88Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j88 j88Var = this.b;
        switch (b) {
            case 0:
                if (j88Var.H) {
                    j88Var.b.invalidate();
                    break;
                }
                break;
            case 1:
                j88Var.h();
                break;
            default:
                int i = j88.r0;
                j88Var.h();
                break;
        }
    }
}
