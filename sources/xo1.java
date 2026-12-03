// default package

import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xo1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ cw1 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;

    public /* synthetic */ xo1(cw1 cw1Var, long j, boolean z) {
        this.b = cw1Var;
        this.d = j;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        boolean z = this.c;
        cw1 cw1Var = this.b;
        switch (b) {
            case 0:
                cw1Var.p9(j, z);
                break;
            default:
                os1 os1Var = cw1Var.a0;
                if (os1Var != null) {
                    MediaController z2 = MediaController.z();
                    if (!os1Var.N2 && !os1Var.u3 && z2.I() && !z2.J() && z2.h1 == os1Var.v3) {
                        os1Var.d1 = false;
                        cy1 cy1Var = os1Var.c1;
                        if (cy1Var != null) {
                            cy1Var.j(i02.a, false);
                        }
                        os1Var.x4 = true;
                        os1Var.u3 = true;
                        a02 a02Var = os1Var.O3;
                        if (a02Var != null) {
                            a02Var.z0(1);
                        }
                        os1Var.C2(0, true);
                        if (z) {
                            os1Var.P = true;
                            l lVar = os1Var.D2;
                            if (lVar != null) {
                                lVar.E.f(1, true, false);
                            }
                            iw6 d0 = iw6.d0(os1Var.R);
                            long j2 = os1Var.F3;
                            cw1 cw1Var2 = os1Var.E3;
                            d0.h2(j2, (cw1Var2 == null || !cw1Var2.x4) ? 0L : cw1Var2.c(), true);
                        }
                        long currentTimeMillis = j > 0 ? System.currentTimeMillis() - j : z2.l1;
                        os1Var.X1 = currentTimeMillis;
                        g02 g02Var = os1Var.Z0;
                        if (g02Var != null) {
                            g02Var.a(currentTimeMillis);
                        }
                        os1Var.j5 = true;
                        os1Var.n2();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ xo1(cw1 cw1Var, boolean z, long j) {
        this.b = cw1Var;
        this.c = z;
        this.d = j;
    }
}
