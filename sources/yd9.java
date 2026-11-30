// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yd9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ee9 b;

    public /* synthetic */ yd9(ee9 ee9Var, byte b) {
        this.a = b;
        this.b = ee9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ee9 ee9Var = this.b;
        switch (b) {
            case 0:
                de9 de9Var = ee9Var.a;
                if (de9Var != null) {
                    de9Var.r();
                    break;
                }
                break;
            case 1:
                ee9Var.c.a(ee9Var.r);
                ce9 ce9Var = ee9Var.d;
                ce9Var.getClass();
                ce9Var.postRunnable(new be9(ce9Var, (byte) 1));
                ee9Var.d = null;
                break;
            default:
                ee9Var.c.q(ee9Var.y);
                break;
        }
    }
}
