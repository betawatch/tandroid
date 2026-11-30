// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v68 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g78 b;

    public /* synthetic */ v68(g78 g78Var, byte b) {
        this.a = b;
        this.b = g78Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g78 g78Var = this.b;
        switch (b) {
            case 0:
                if (g78Var.H) {
                    g78Var.b.invalidate();
                    break;
                }
                break;
            case 1:
                g78Var.h();
                break;
            default:
                int i = g78.r0;
                g78Var.h();
                break;
        }
    }
}
