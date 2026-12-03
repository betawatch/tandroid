// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class xt9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ au9 b;

    public /* synthetic */ xt9(au9 au9Var, byte b) {
        this.a = b;
        this.b = au9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        au9 au9Var = this.b;
        switch (b) {
            case 0:
                au9Var.c();
                break;
            default:
                au9Var.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(j63.h).setDuration(280L).start();
                au9Var.c = System.currentTimeMillis();
                au9Var.invalidate();
                try {
                    au9Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                ol.e3(au9Var.h, 59500L);
                break;
        }
    }
}
