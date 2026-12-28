// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zu8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ av8 b;

    public /* synthetic */ zu8(av8 av8Var, byte b) {
        this.a = b;
        this.b = av8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        av8 av8Var = this.b;
        switch (b) {
            case 0:
                av8Var.r();
                break;
            case 1:
                av8Var.m(0L);
                break;
            case 2:
                zu8 zu8Var = av8Var.O;
                ccf ccfVar = av8Var.e;
                if (ccfVar != null && av8Var.J != null) {
                    long S = ccfVar.S();
                    if (av8Var.getDuration() > 1) {
                        float duration = S / av8Var.getDuration();
                        if (!av8Var.J.s1) {
                            kgb kgbVar = av8Var.d;
                            if ((duration < kgbVar.Z || duration > kgbVar.a0) && System.currentTimeMillis() - av8Var.N > 500) {
                                av8Var.N = System.currentTimeMillis();
                                ccf ccfVar2 = av8Var.e;
                                S = (long) (av8Var.d.Z * av8Var.getDuration());
                                ccfVar2.p0(S, false);
                                av8Var.w(true);
                                av8Var.y(true);
                                av8Var.J.setProgress(av8Var.e.S());
                            }
                        }
                        av8Var.w(S < av8Var.M);
                        av8Var.y(S < av8Var.M);
                        av8Var.J.setProgress(av8Var.e.S());
                    } else {
                        av8Var.J.setProgress(av8Var.e.S());
                    }
                    if (av8Var.e.c0()) {
                        nm.r(zu8Var);
                        nm.i3(zu8Var, (long) (1000.0f / nm.r));
                    }
                    av8Var.M = S;
                    break;
                }
                break;
            case 3:
                zu8 zu8Var2 = av8Var.P;
                if (av8Var.H != null && av8Var.e == null && av8Var.y == null && av8Var.J != null && !av8Var.i()) {
                    long S2 = av8Var.H.S();
                    kgb kgbVar2 = av8Var.d;
                    if (kgbVar2 != null) {
                        float f = S2;
                        float f2 = kgbVar2.E;
                        float f3 = kgbVar2.C;
                        if ((f < f2 * f3 || f > kgbVar2.F * f3) && System.currentTimeMillis() - av8Var.N > 500) {
                            av8Var.N = System.currentTimeMillis();
                            ccf ccfVar3 = av8Var.H;
                            S2 = (long) (av8Var.d.E * r3.C);
                            ccfVar3.p0(S2, false);
                        }
                    }
                    av8Var.J.setProgress(S2);
                    if (av8Var.H.c0()) {
                        nm.r(zu8Var2);
                        nm.i3(zu8Var2, (long) (1000.0f / nm.r));
                        break;
                    }
                }
                break;
            case 4:
                zu8 zu8Var3 = av8Var.Q;
                if (av8Var.y != null && av8Var.e == null && !av8Var.i() && av8Var.J != null) {
                    long S3 = av8Var.y.S();
                    kgb kgbVar3 = av8Var.d;
                    if (kgbVar3 != null) {
                        float f4 = S3;
                        float f5 = kgbVar3.s0;
                        float f6 = kgbVar3.q0;
                        if ((f4 < f5 * f6 || f4 > kgbVar3.t0 * f6) && System.currentTimeMillis() - av8Var.N > 500) {
                            av8Var.N = System.currentTimeMillis();
                            ccf ccfVar4 = av8Var.y;
                            S3 = (long) (av8Var.d.s0 * r4.q0);
                            ccfVar4.p0(S3, false);
                            av8Var.w(true);
                        }
                    }
                    av8Var.J.setProgress(S3);
                    if (av8Var.y.c0()) {
                        nm.r(zu8Var3);
                        nm.i3(zu8Var3, (long) (1000.0f / nm.r));
                        break;
                    }
                }
                break;
            default:
                z9f z9fVar = av8Var.n;
                if (z9fVar != null) {
                    lk4 lk4Var = z9fVar.b;
                    if (lk4Var != null) {
                        lk4Var.postRunnable(new jk4(lk4Var, b2));
                    }
                    z9fVar.a = null;
                    av8Var.removeView(av8Var.n);
                    av8Var.n = null;
                    break;
                }
                break;
        }
    }
}
