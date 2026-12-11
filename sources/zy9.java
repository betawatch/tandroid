// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class zy9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gz9 b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ zy9(gz9 gz9Var, Runnable runnable, byte b) {
        this.a = b;
        this.b = gz9Var;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        gz9 gz9Var = this.b;
        switch (b) {
            case 0:
                if (!gz9Var.h) {
                    runnable.run();
                    break;
                }
                break;
            default:
                if (!gz9Var.h) {
                    gz9Var.h = true;
                    gz9Var.e.C();
                    gz9Var.b.removeCallbacks(gz9Var.n);
                    a94 a94Var = gz9Var.f;
                    if (a94Var != null) {
                        a94Var.g1();
                        gz9Var.f = null;
                    }
                    gz9Var.g = null;
                    gz9Var.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
