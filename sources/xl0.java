// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class xl0 implements paf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zl0 b;

    public /* synthetic */ xl0(zl0 zl0Var, byte b) {
        this.a = b;
        this.b = zl0Var;
    }

    @Override // paf
    public final void run() {
        byte b = this.a;
        zl0 zl0Var = this.b;
        switch (b) {
            case 0:
                if (!zl0Var.d.isEmpty()) {
                    zl0Var.s = true;
                    break;
                } else {
                    mf3 mf3Var = zl0Var.h;
                    mf3Var.getClass();
                    mf3Var.b();
                    mb3.c();
                    break;
                }
            case 1:
                zl0Var.r++;
                zl0Var.u();
                break;
            default:
                m55 m55Var = zl0Var.n;
                if (m55Var != null) {
                    m55Var.a();
                }
                zl0Var.d.clear();
                break;
        }
    }
}
