// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class wk9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zk9 b;

    public /* synthetic */ wk9(zk9 zk9Var, byte b) {
        this.a = b;
        this.b = zk9Var;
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
                zk9 zk9Var = this.b;
                bl9 bl9Var = zk9Var.T;
                try {
                    zk9Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                bl9Var.q0 = bl9Var.a0.indexOf(zk9Var.e);
                bl9Var.p0 = zk9Var.e;
                bl9Var.invalidate();
                break;
        }
    }
}
