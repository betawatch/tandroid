// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class wl9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zl9 b;

    public /* synthetic */ wl9(zl9 zl9Var, byte b) {
        this.a = b;
        this.b = zl9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                if (this.b.a.getImageReceiver().x() != null && !this.b.a.getImageReceiver().x().m0 && !this.b.a.getImageReceiver().x().u()) {
                    this.b.a.getImageReceiver().x().start();
                }
                this.b.I = false;
                break;
            default:
                zl9 zl9Var = this.b;
                bm9 bm9Var = zl9Var.T;
                try {
                    zl9Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                bm9Var.q0 = bm9Var.a0.indexOf(zl9Var.e);
                bm9Var.p0 = zl9Var.e;
                bm9Var.invalidate();
                break;
        }
    }
}
