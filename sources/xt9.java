// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
                au9Var.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(k63.h).setDuration(280L).start();
                au9Var.c = System.currentTimeMillis();
                au9Var.invalidate();
                try {
                    au9Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                pl.f3(au9Var.h, 59500L);
                break;
        }
    }
}
