// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class xo4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ep4 b;

    public /* synthetic */ xo4(ep4 ep4Var, byte b) {
        this.a = b;
        this.b = ep4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ep4 ep4Var = this.b;
        switch (b) {
            case 0:
                ep4Var.t();
                if (ep4Var.b.f()) {
                    am.g3(this, 500L);
                    break;
                }
                break;
            default:
                if (!ep4Var.b.I()) {
                    ep4Var.x = false;
                    ep4Var.q(false);
                    ep4Var.z = false;
                    break;
                } else {
                    am.g3(this, 1500L);
                    break;
                }
        }
    }
}
