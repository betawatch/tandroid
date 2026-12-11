// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class zv9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cw9 b;

    public /* synthetic */ zv9(cw9 cw9Var, byte b) {
        this.a = b;
        this.b = cw9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cw9 cw9Var = this.b;
        switch (b) {
            case 0:
                cw9Var.c();
                break;
            default:
                cw9Var.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(r63.h).setDuration(280L).start();
                cw9Var.c = System.currentTimeMillis();
                cw9Var.invalidate();
                try {
                    cw9Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                am.g3(cw9Var.h, 59500L);
                break;
        }
    }
}
