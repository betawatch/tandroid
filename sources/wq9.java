// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ar9 b;

    public /* synthetic */ wq9(ar9 ar9Var, byte b) {
        this.a = b;
        this.b = ar9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ar9 ar9Var = this.b;
        switch (b) {
            case 0:
                ar9Var.c();
                break;
            default:
                ar9Var.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(t43.h).setDuration(280L).start();
                ar9Var.c = System.currentTimeMillis();
                ar9Var.invalidate();
                try {
                    ar9Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                gl.e3(ar9Var.h, 59500L);
                break;
        }
    }
}
