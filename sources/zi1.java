// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zi1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ij1 b;

    public /* synthetic */ zi1(ij1 ij1Var, byte b) {
        this.a = b;
        this.b = ij1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ij1 ij1Var = this.b;
        switch (b) {
            case 0:
                ij1Var.m0(true);
                break;
            case 1:
                ij1Var.l0 = true;
                ij1Var.n0();
                break;
            case 2:
                ij1Var.E = null;
                ij1Var.F = null;
                ij1Var.n0 = null;
                ij1Var.o0 = null;
                ij1Var.q0 = null;
                ij1Var.p0 = null;
                ij1Var.r0 = 0.0d;
                ij1Var.j0(false, true);
                ij1Var.f.n(null, null, ij1Var.w, null);
                ij1Var.n.setAnimation(ij1Var.L);
                ij1Var.L.I(0);
                break;
            default:
                ij1Var.l0 = true;
                if (ij1Var.y.length() > 0) {
                    ij1Var.e0(ij1Var.y.getText().toString());
                }
                ij1Var.n0();
                break;
        }
    }
}
