// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yp8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zp8 b;

    public /* synthetic */ yp8(zp8 zp8Var, byte b) {
        this.a = b;
        this.b = zp8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        zp8 zp8Var = this.b;
        switch (b) {
            case 0:
            case 5:
                zp8Var.r();
                break;
            case 1:
                zp8Var.m(0L);
                break;
            case 2:
                yp8 yp8Var = zp8Var.L;
                jjc jjcVar = zp8Var.e;
                if (jjcVar != null && zp8Var.G != null) {
                    long S = jjcVar.S();
                    if (zp8Var.getDuration() > 1) {
                        float duration = S / zp8Var.getDuration();
                        if (!zp8Var.G.n1) {
                            zbb zbbVar = zp8Var.d;
                            if ((duration < zbbVar.Z || duration > zbbVar.a0) && System.currentTimeMillis() - zp8Var.K > 500) {
                                zp8Var.K = System.currentTimeMillis();
                                jjc jjcVar2 = zp8Var.e;
                                S = (long) (zp8Var.d.Z * zp8Var.getDuration());
                                jjcVar2.p0(S, false);
                                zp8Var.w(true);
                                zp8Var.y(true);
                                zp8Var.G.setProgress(zp8Var.e.S());
                            }
                        }
                        zp8Var.w(S < zp8Var.J);
                        zp8Var.y(S < zp8Var.J);
                        zp8Var.G.setProgress(zp8Var.e.S());
                    } else {
                        zp8Var.G.setProgress(zp8Var.e.S());
                    }
                    if (zp8Var.e.c0()) {
                        hl.r(yp8Var);
                        hl.e3(yp8Var, (long) (1000.0f / hl.r));
                    }
                    zp8Var.J = S;
                    break;
                }
                break;
            case 3:
                yp8 yp8Var2 = zp8Var.M;
                if (zp8Var.E != null && zp8Var.e == null && zp8Var.y == null && zp8Var.G != null && !zp8Var.i()) {
                    long S2 = zp8Var.E.S();
                    zbb zbbVar2 = zp8Var.d;
                    if (zbbVar2 != null) {
                        float f = S2;
                        float f2 = zbbVar2.E;
                        float f3 = zbbVar2.C;
                        if ((f < f2 * f3 || f > zbbVar2.F * f3) && System.currentTimeMillis() - zp8Var.K > 500) {
                            zp8Var.K = System.currentTimeMillis();
                            jjc jjcVar3 = zp8Var.E;
                            S2 = (long) (zp8Var.d.E * r3.C);
                            jjcVar3.p0(S2, false);
                        }
                    }
                    zp8Var.G.setProgress(S2);
                    if (zp8Var.E.c0()) {
                        hl.r(yp8Var2);
                        hl.e3(yp8Var2, (long) (1000.0f / hl.r));
                        break;
                    }
                }
                break;
            case 4:
                yp8 yp8Var3 = zp8Var.N;
                if (zp8Var.y != null && zp8Var.e == null && !zp8Var.i() && zp8Var.G != null) {
                    long S3 = zp8Var.y.S();
                    zbb zbbVar3 = zp8Var.d;
                    if (zbbVar3 != null) {
                        float f4 = S3;
                        float f5 = zbbVar3.s0;
                        float f6 = zbbVar3.q0;
                        if ((f4 < f5 * f6 || f4 > zbbVar3.t0 * f6) && System.currentTimeMillis() - zp8Var.K > 500) {
                            zp8Var.K = System.currentTimeMillis();
                            jjc jjcVar4 = zp8Var.y;
                            S3 = (long) (zp8Var.d.s0 * r4.q0);
                            jjcVar4.p0(S3, false);
                            zp8Var.w(true);
                        }
                    }
                    zp8Var.G.setProgress(S3);
                    if (zp8Var.y.c0()) {
                        hl.r(yp8Var3);
                        hl.e3(yp8Var3, (long) (1000.0f / hl.r));
                        break;
                    }
                }
                break;
            default:
                jic jicVar = zp8Var.n;
                if (jicVar != null) {
                    ug4 ug4Var = jicVar.b;
                    if (ug4Var != null) {
                        ug4Var.postRunnable(new sg4(ug4Var, b2));
                    }
                    jicVar.a = null;
                    zp8Var.removeView(zp8Var.n);
                    zp8Var.n = null;
                    break;
                }
                break;
        }
    }
}
