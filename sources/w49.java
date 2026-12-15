// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class w49 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a59 b;

    public /* synthetic */ w49(a59 a59Var, byte b) {
        this.a = b;
        this.b = a59Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a59 a59Var = this.b;
        switch (b) {
            case 0:
                if (!a59Var.T && !a59Var.S) {
                    a59Var.a(1.0f);
                    break;
                }
                break;
            default:
                if (!a59Var.T && !a59Var.S) {
                    em0.d(a59Var.F, a59Var.h);
                    a59Var.G.d();
                    y1d y1dVar = a59Var.r;
                    w49 w49Var = new w49(a59Var, (byte) 0);
                    s1d s1dVar = y1dVar.E;
                    if (s1dVar == null) {
                        w49Var.run();
                        break;
                    } else if (s1dVar.b == null) {
                        s1dVar.d = w49Var;
                        break;
                    } else {
                        w49Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
