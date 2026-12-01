// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class zc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ed4 b;

    public /* synthetic */ zc4(ed4 ed4Var, byte b) {
        this.a = b;
        this.b = ed4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ed4 ed4Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = ed4Var.l;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            default:
                Runnable runnable2 = ed4Var.l;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
