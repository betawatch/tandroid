// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wt9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zt9 b;

    public /* synthetic */ wt9(zt9 zt9Var, byte b) {
        this.a = b;
        this.b = zt9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zt9 zt9Var = this.b;
        switch (b) {
            case 0:
                zt9Var.c();
                break;
            default:
                zt9Var.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(j63.h).setDuration(280L).start();
                zt9Var.c = System.currentTimeMillis();
                zt9Var.invalidate();
                try {
                    zt9Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                ol.e3(zt9Var.h, 59500L);
                break;
        }
    }
}
