// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class x89 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a99 b;

    public /* synthetic */ x89(a99 a99Var, byte b) {
        this.a = b;
        this.b = a99Var;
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
                a99 a99Var = this.b;
                c99 c99Var = a99Var.T;
                try {
                    a99Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                c99Var.q0 = c99Var.a0.indexOf(a99Var.e);
                c99Var.p0 = a99Var.e;
                c99Var.invalidate();
                break;
        }
    }
}
