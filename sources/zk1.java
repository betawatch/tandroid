// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class zk1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jl1 b;

    public /* synthetic */ zk1(jl1 jl1Var, byte b) {
        this.a = b;
        this.b = jl1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jl1 jl1Var = this.b;
        switch (b) {
            case 0:
                jl1Var.s0(true);
                break;
            case 1:
                jl1Var.y = null;
                jl1Var.H = null;
                jl1Var.p0 = null;
                jl1Var.q0 = null;
                jl1Var.s0 = null;
                jl1Var.r0 = null;
                jl1Var.t0 = 0.0d;
                jl1Var.p0(false, true);
                jl1Var.e.m(null, null, jl1Var.s, null);
                jl1Var.h.setAnimation(jl1Var.N);
                jl1Var.N.I(0);
                break;
            case 2:
                jl1Var.n0 = true;
                jl1Var.t0();
                break;
            case 3:
                jl1Var.s0(false);
                vwc vwcVar = jl1Var.x0;
                if (vwcVar != null) {
                    vwcVar.a(jl1Var, Long.valueOf(jl1Var.m0));
                    break;
                }
                break;
            case 4:
                jl1Var.s0(false);
                vwc vwcVar2 = jl1Var.x0;
                if (vwcVar2 != null) {
                    vwcVar2.a(jl1Var, Long.valueOf(jl1Var.m0));
                    break;
                }
                break;
            default:
                jl1Var.n0 = true;
                if (jl1Var.x.length() > 0) {
                    jl1Var.j0(jl1Var.x.getText().toString());
                }
                jl1Var.t0();
                break;
        }
    }
}
