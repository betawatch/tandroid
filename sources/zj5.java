// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class zj5 implements o4a {
    public final /* synthetic */ ak5 a;

    public zj5(ak5 ak5Var) {
        this.a = ak5Var;
    }

    @Override // o4a
    public final to6 S0() {
        return this.a.x.U1;
    }

    @Override // o4a
    public final boolean T1(int i) {
        return true;
    }

    @Override // o4a
    public final void s(int i) {
        ak5 ak5Var = this.a;
        bk5 bk5Var = ak5Var.x;
        if (i < 0 || i != ak5Var.n || ak5Var.h) {
            return;
        }
        int i2 = ak5Var.f - 1;
        boolean z = bk5Var.p1.getVisibility() == 0;
        ak5Var.f();
        if (ak5Var.f > i2) {
            bk5Var.E0(i2);
        }
        if (ak5Var.d.e() || !bk5Var.j1.Y0()) {
            return;
        }
        bk5Var.p1.e(false, z);
    }

    @Override // o4a
    public final to6 u1() {
        return null;
    }

    @Override // o4a
    public final void l2(ArrayList arrayList) {
    }
}
