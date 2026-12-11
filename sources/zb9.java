// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class zb9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cc9 b;

    public /* synthetic */ zb9(cc9 cc9Var, byte b) {
        this.a = b;
        this.b = cc9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                if (this.b.a.getImageReceiver().y() != null && !this.b.a.getImageReceiver().y().l0 && !this.b.a.getImageReceiver().y().u()) {
                    this.b.a.getImageReceiver().y().start();
                }
                this.b.F = false;
                break;
            default:
                cc9 cc9Var = this.b;
                ec9 ec9Var = cc9Var.Q;
                try {
                    cc9Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                ec9Var.n0 = ec9Var.U.indexOf(cc9Var.e);
                ec9Var.m0 = cc9Var.e;
                ec9Var.invalidate();
                break;
        }
    }
}
