// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y08 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c18 b;

    public /* synthetic */ y08(c18 c18Var, byte b) {
        this.a = b;
        this.b = c18Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c18 c18Var = this.b;
        switch (b) {
            case 0:
                if (c18Var.j2) {
                    c18Var.j2 = false;
                    c18Var.b2.setLoading(false);
                    c18Var.W0();
                    break;
                }
                break;
            case 1:
                if (!c18Var.h2) {
                    c18Var.h2 = true;
                    c18Var.g2 = false;
                    c18Var.f2 = false;
                    c18Var.dismiss();
                    Runnable runnable = c18Var.q2;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                if (!c18Var.i2) {
                    c18Var.i2 = true;
                    Runnable runnable2 = c18Var.s2;
                    if (runnable2 != null) {
                        runnable2.run();
                        break;
                    }
                }
                break;
            case 2:
                c18Var.V0();
                break;
            default:
                c18Var.dismiss();
                break;
        }
    }
}
