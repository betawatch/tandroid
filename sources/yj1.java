// default package

import java.io.Serializable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yj1 implements eua, vd, xmc {
    public final /* synthetic */ vk1 a;

    public /* synthetic */ yj1(vk1 vk1Var) {
        this.a = vk1Var;
    }

    @Override // eua
    public final int b() {
        return this.a.R0;
    }

    @Override // xmc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        vk1 vk1Var = this.a;
        zj1 zj1Var = vk1Var.s1;
        int i = vk1Var.o0;
        long j = vk1Var.p0;
        int i2 = ((iic) obj).d;
        if (i2 != 1) {
            if (i2 == 4) {
                vk1Var.m0.presentFragment(new zh1(j));
            }
        } else {
            if (vk1Var.r0 >= mj7.s1(i).n4.c2.f()) {
                vk1Var.j1 = !vk1Var.j1;
                bm.r(zj1Var);
                bm.g3(zj1Var, 1000L);
                vk1Var.X0.h3.O(true);
                return;
            }
            if (vk1Var.q0 != null) {
                cb6 cb6Var = new cb6(30, vk1Var.o0, vk1Var.n0, vk1Var.getContext(), vk1Var.m0);
                cb6Var.n1(j);
                cb6Var.l1(vk1Var.q0, true);
                mj7.s1(i).G0().b(j, vk1Var.q0, new y0(vk1Var, cb6Var, (byte) 17));
            }
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        this.a.m0.presentFragment(new vhc(6, null));
    }
}
