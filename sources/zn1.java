// default package

import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zn1 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ ov1 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;

    public /* synthetic */ zn1(ov1 ov1Var, long j, boolean z) {
        this.b = ov1Var;
        this.d = j;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        boolean z = this.c;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                ov1Var.p9(j, z);
                break;
            default:
                as1 as1Var = ov1Var.a0;
                if (as1Var != null) {
                    MediaController z2 = MediaController.z();
                    if (!as1Var.N2 && !as1Var.u3 && z2.I() && !z2.J() && z2.h1 == as1Var.v3) {
                        as1Var.d1 = false;
                        ox1 ox1Var = as1Var.c1;
                        if (ox1Var != null) {
                            ox1Var.j(uz1.a, false);
                        }
                        as1Var.x4 = true;
                        as1Var.u3 = true;
                        mz1 mz1Var = as1Var.O3;
                        if (mz1Var != null) {
                            mz1Var.z0(1);
                        }
                        as1Var.E2(0, true);
                        if (z) {
                            as1Var.P = true;
                            l lVar = as1Var.D2;
                            if (lVar != null) {
                                lVar.E.f(1, true, false);
                            }
                            nv6 d0 = nv6.d0(as1Var.R);
                            long j2 = as1Var.F3;
                            ov1 ov1Var2 = as1Var.E3;
                            d0.h2(j2, (ov1Var2 == null || !ov1Var2.x4) ? 0L : ov1Var2.c(), true);
                        }
                        long currentTimeMillis = j > 0 ? System.currentTimeMillis() - j : z2.l1;
                        as1Var.X1 = currentTimeMillis;
                        sz1 sz1Var = as1Var.Z0;
                        if (sz1Var != null) {
                            sz1Var.a(currentTimeMillis);
                        }
                        as1Var.j5 = true;
                        as1Var.p2();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ zn1(ov1 ov1Var, boolean z, long j) {
        this.b = ov1Var;
        this.c = z;
        this.d = j;
    }
}
