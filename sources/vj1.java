// default package

import java.io.Serializable;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vj1 implements xva, vd, aqc {
    public final /* synthetic */ sk1 a;

    public /* synthetic */ vj1(sk1 sk1Var) {
        this.a = sk1Var;
    }

    @Override // xva
    public final int b() {
        return this.a.R0;
    }

    @Override // aqc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        sk1 sk1Var = this.a;
        wj1 wj1Var = sk1Var.s1;
        int i = sk1Var.o0;
        long j = sk1Var.p0;
        int i2 = ((ykc) obj).d;
        if (i2 != 1) {
            if (i2 == 4) {
                sk1Var.m0.presentFragment(new wh1(j));
            }
        } else {
            if (sk1Var.r0 >= pk7.u1(i).n4.i2.f()) {
                sk1Var.j1 = !sk1Var.j1;
                bm.r(wj1Var);
                bm.h3(wj1Var, 1000L);
                sk1Var.X0.g3.O(true);
                return;
            }
            if (sk1Var.q0 != null) {
                qb6 qb6Var = new qb6(30, sk1Var.o0, sk1Var.n0, sk1Var.getContext(), sk1Var.m0);
                qb6Var.o1(j);
                qb6Var.m1(sk1Var.q0, true);
                pk7.u1(i).G0().b(j, sk1Var.q0, new y0(sk1Var, qb6Var, (byte) 17));
            }
        }
    }

    @Override // vd
    public final void u(de deVar, int i) {
        this.a.m0.presentFragment(new lkc(6, null));
    }
}
