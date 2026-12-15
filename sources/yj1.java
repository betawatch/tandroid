// default package

import java.io.Serializable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yj1 implements aua, vd, omc {
    public final /* synthetic */ vk1 a;

    public /* synthetic */ yj1(vk1 vk1Var) {
        this.a = vk1Var;
    }

    @Override // aua
    public final int b() {
        return this.a.R0;
    }

    @Override // omc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        vk1 vk1Var = this.a;
        zj1 zj1Var = vk1Var.s1;
        int i = vk1Var.o0;
        long j = vk1Var.p0;
        int i2 = ((zhc) obj).d;
        if (i2 != 1) {
            if (i2 == 4) {
                vk1Var.m0.presentFragment(new zh1(j));
            }
        } else {
            if (vk1Var.r0 >= ij7.s1(i).n4.c2.f()) {
                vk1Var.j1 = !vk1Var.j1;
                bm.r(zj1Var);
                bm.g3(zj1Var, 1000L);
                vk1Var.X0.h3.O(true);
                return;
            }
            if (vk1Var.q0 != null) {
                za6 za6Var = new za6(30, vk1Var.o0, vk1Var.n0, vk1Var.getContext(), vk1Var.m0);
                za6Var.n1(j);
                za6Var.l1(vk1Var.q0, true);
                ij7.s1(i).G0().b(j, vk1Var.q0, new y0(vk1Var, za6Var, (byte) 17));
            }
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        this.a.m0.presentFragment(new mhc(6, null));
    }
}
