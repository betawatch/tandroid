// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class wn4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ do4 b;

    public /* synthetic */ wn4(do4 do4Var, byte b) {
        this.a = b;
        this.b = do4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        do4 do4Var = this.b;
        switch (b) {
            case 0:
                do4Var.t();
                if (do4Var.b.g()) {
                    pm.i3(this, 500L);
                    break;
                }
                break;
            default:
                if (!do4Var.b.D()) {
                    do4Var.y = false;
                    do4Var.q(false);
                    do4Var.A = false;
                    break;
                } else {
                    pm.i3(this, 1500L);
                    break;
                }
        }
    }
}
