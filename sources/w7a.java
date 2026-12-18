// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class w7a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d8a b;
    public final /* synthetic */ Runnable c;

    public /* synthetic */ w7a(d8a d8aVar, Runnable runnable, byte b) {
        this.a = b;
        this.b = d8aVar;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.c;
        d8a d8aVar = this.b;
        switch (b) {
            case 0:
                if (!d8aVar.h) {
                    runnable.run();
                    break;
                }
                break;
            default:
                if (!d8aVar.h) {
                    d8aVar.h = true;
                    d8aVar.e.C();
                    d8aVar.b.removeCallbacks(d8aVar.n);
                    vc4 vc4Var = d8aVar.f;
                    if (vc4Var != null) {
                        vc4Var.h1();
                        d8aVar.f = null;
                    }
                    d8aVar.g = null;
                    d8aVar.a.quitSafely();
                }
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
        }
    }
}
