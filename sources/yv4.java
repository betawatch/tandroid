// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class yv4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv4 b;

    public /* synthetic */ yv4(zv4 zv4Var, byte b) {
        this.a = b;
        this.b = zv4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zv4 zv4Var = this.b;
        switch (b) {
            case 0:
                if (zv4Var.d.K == zv4Var) {
                    zv4Var.d.a0 = false;
                    zv4Var.d.b0 = null;
                    zv4Var.d.h();
                    break;
                }
                break;
            default:
                if (zv4Var.d.K == zv4Var && !zv4Var.b) {
                    zv4Var.d.a0 = true;
                    Runnable runnable = zv4Var.d.b0;
                    zv4Var.d.b0 = null;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
