// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class xj5 implements l4a {
    public final /* synthetic */ yj5 a;

    public xj5(yj5 yj5Var) {
        this.a = yj5Var;
    }

    @Override // l4a
    public final ro6 S0() {
        return this.a.x.U1;
    }

    @Override // l4a
    public final boolean T1(int i) {
        return true;
    }

    @Override // l4a
    public final void s(int i) {
        yj5 yj5Var = this.a;
        zj5 zj5Var = yj5Var.x;
        if (i < 0 || i != yj5Var.n || yj5Var.h) {
            return;
        }
        int i2 = yj5Var.f - 1;
        boolean z = zj5Var.p1.getVisibility() == 0;
        yj5Var.f();
        if (yj5Var.f > i2) {
            zj5Var.E0(i2);
        }
        if (yj5Var.d.e() || !zj5Var.j1.Y0()) {
            return;
        }
        zj5Var.p1.e(false, z);
    }

    @Override // l4a
    public final ro6 u1() {
        return null;
    }

    @Override // l4a
    public final void l2(ArrayList arrayList) {
    }
}
