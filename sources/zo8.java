// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zo8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ap8 b;

    public /* synthetic */ zo8(ap8 ap8Var, byte b) {
        this.a = b;
        this.b = ap8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        ap8 ap8Var = this.b;
        switch (b) {
            case 0:
            case 5:
                ap8Var.r();
                break;
            case 1:
                ap8Var.m(0L);
                break;
            case 2:
                zo8 zo8Var = ap8Var.L;
                mic micVar = ap8Var.e;
                if (micVar != null && ap8Var.G != null) {
                    long S = micVar.S();
                    if (ap8Var.getDuration() > 1) {
                        float duration = S / ap8Var.getDuration();
                        if (!ap8Var.G.n1) {
                            zab zabVar = ap8Var.d;
                            if ((duration < zabVar.Z || duration > zabVar.a0) && System.currentTimeMillis() - ap8Var.K > 500) {
                                ap8Var.K = System.currentTimeMillis();
                                mic micVar2 = ap8Var.e;
                                S = (long) (ap8Var.d.Z * ap8Var.getDuration());
                                micVar2.p0(S, false);
                                ap8Var.w(true);
                                ap8Var.y(true);
                                ap8Var.G.setProgress(ap8Var.e.S());
                            }
                        }
                        ap8Var.w(S < ap8Var.J);
                        ap8Var.y(S < ap8Var.J);
                        ap8Var.G.setProgress(ap8Var.e.S());
                    } else {
                        ap8Var.G.setProgress(ap8Var.e.S());
                    }
                    if (ap8Var.e.c0()) {
                        hm.r(zo8Var);
                        hm.d3(zo8Var, (long) (1000.0f / hm.r));
                    }
                    ap8Var.J = S;
                    break;
                }
                break;
            case 3:
                zo8 zo8Var2 = ap8Var.M;
                if (ap8Var.E != null && ap8Var.e == null && ap8Var.y == null && ap8Var.G != null && !ap8Var.i()) {
                    long S2 = ap8Var.E.S();
                    zab zabVar2 = ap8Var.d;
                    if (zabVar2 != null) {
                        float f = S2;
                        float f2 = zabVar2.E;
                        float f3 = zabVar2.C;
                        if ((f < f2 * f3 || f > zabVar2.F * f3) && System.currentTimeMillis() - ap8Var.K > 500) {
                            ap8Var.K = System.currentTimeMillis();
                            mic micVar3 = ap8Var.E;
                            S2 = (long) (ap8Var.d.E * r3.C);
                            micVar3.p0(S2, false);
                        }
                    }
                    ap8Var.G.setProgress(S2);
                    if (ap8Var.E.c0()) {
                        hm.r(zo8Var2);
                        hm.d3(zo8Var2, (long) (1000.0f / hm.r));
                        break;
                    }
                }
                break;
            case 4:
                zo8 zo8Var3 = ap8Var.N;
                if (ap8Var.y != null && ap8Var.e == null && !ap8Var.i() && ap8Var.G != null) {
                    long S3 = ap8Var.y.S();
                    zab zabVar3 = ap8Var.d;
                    if (zabVar3 != null) {
                        float f4 = S3;
                        float f5 = zabVar3.s0;
                        float f6 = zabVar3.q0;
                        if ((f4 < f5 * f6 || f4 > zabVar3.t0 * f6) && System.currentTimeMillis() - ap8Var.K > 500) {
                            ap8Var.K = System.currentTimeMillis();
                            mic micVar4 = ap8Var.y;
                            S3 = (long) (ap8Var.d.s0 * r4.q0);
                            micVar4.p0(S3, false);
                            ap8Var.w(true);
                        }
                    }
                    ap8Var.G.setProgress(S3);
                    if (ap8Var.y.c0()) {
                        hm.r(zo8Var3);
                        hm.d3(zo8Var3, (long) (1000.0f / hm.r));
                        break;
                    }
                }
                break;
            default:
                mhc mhcVar = ap8Var.n;
                if (mhcVar != null) {
                    vg4 vg4Var = mhcVar.b;
                    if (vg4Var != null) {
                        vg4Var.postRunnable(new tg4(vg4Var, b2));
                    }
                    mhcVar.a = null;
                    ap8Var.removeView(ap8Var.n);
                    ap8Var.n = null;
                    break;
                }
                break;
        }
    }
}
