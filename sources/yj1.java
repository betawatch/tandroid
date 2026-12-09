// default package

import java.io.Serializable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yj1 implements ysa, vd, elc {
    public final /* synthetic */ vk1 a;

    public /* synthetic */ yj1(vk1 vk1Var) {
        this.a = vk1Var;
    }

    @Override // ysa
    public final int b() {
        return this.a.R0;
    }

    @Override // elc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        vk1 vk1Var = this.a;
        zj1 zj1Var = vk1Var.s1;
        int i = vk1Var.o0;
        long j = vk1Var.p0;
        int i2 = ((sgc) obj).d;
        if (i2 != 1) {
            if (i2 == 4) {
                vk1Var.m0.presentFragment(new yh1(j));
            }
        } else {
            if (vk1Var.r0 >= xi7.s1(i).n4.e2.f()) {
                vk1Var.j1 = !vk1Var.j1;
                bm.r(zj1Var);
                bm.g3(zj1Var, 1000L);
                vk1Var.X0.h3.O(true);
                return;
            }
            if (vk1Var.q0 != null) {
                fa6 fa6Var = new fa6(30, vk1Var.o0, vk1Var.n0, vk1Var.getContext(), vk1Var.m0);
                fa6Var.n1(j);
                fa6Var.l1(vk1Var.q0, true);
                xi7.s1(i).G0().b(j, vk1Var.q0, new y0(vk1Var, fa6Var, (byte) 17));
            }
        }
    }

    @Override // vd
    public final void m(de deVar, int i) {
        this.a.m0.presentFragment(new fgc(6, null));
    }
}
