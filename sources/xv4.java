// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xv4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv4 b;

    public /* synthetic */ xv4(yv4 yv4Var, byte b) {
        this.a = b;
        this.b = yv4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yv4 yv4Var = this.b;
        switch (b) {
            case 0:
                if (yv4Var.d.K == yv4Var) {
                    yv4Var.d.a0 = false;
                    yv4Var.d.b0 = null;
                    yv4Var.d.h();
                    break;
                }
                break;
            default:
                if (yv4Var.d.K == yv4Var && !yv4Var.b) {
                    yv4Var.d.a0 = true;
                    Runnable runnable = yv4Var.d.b0;
                    yv4Var.d.b0 = null;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
