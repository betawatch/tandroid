// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class z39 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d49 b;

    public /* synthetic */ z39(d49 d49Var, byte b) {
        this.a = b;
        this.b = d49Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d49 d49Var = this.b;
        switch (b) {
            case 0:
                if (!d49Var.T && !d49Var.S) {
                    d49Var.a(1.0f);
                    break;
                }
                break;
            default:
                if (!d49Var.T && !d49Var.S) {
                    dm0.d(d49Var.F, d49Var.h);
                    d49Var.G.d();
                    b0d b0dVar = d49Var.r;
                    z39 z39Var = new z39(d49Var, (byte) 0);
                    vzc vzcVar = b0dVar.E;
                    if (vzcVar == null) {
                        z39Var.run();
                        break;
                    } else if (vzcVar.b == null) {
                        vzcVar.d = z39Var;
                        break;
                    } else {
                        z39Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
