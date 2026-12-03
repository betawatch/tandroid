// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y49 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c59 b;

    public /* synthetic */ y49(c59 c59Var, byte b) {
        this.a = b;
        this.b = c59Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c59 c59Var = this.b;
        switch (b) {
            case 0:
                if (c59Var.h == null && c59Var.d != null && !c59Var.isFinished && c59Var.getParentActivity() != null) {
                    c59Var.g0(c59Var.d.H0(), 0.0f, true);
                    c59Var.h.setVisibility(4);
                    r04 r04Var = c59Var.y;
                    if (r04Var != null) {
                        r04Var.setVisibility(4);
                        break;
                    }
                }
                break;
            case 1:
                r04 r04Var2 = c59Var.y;
                if (r04Var2 != null) {
                    r04Var2.invalidate();
                }
                c59Var.n0();
                break;
            default:
                c59Var.l0();
                break;
        }
    }
}
