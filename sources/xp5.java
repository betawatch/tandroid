// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xp5 implements vca {
    public final /* synthetic */ yp5 a;

    public xp5(yp5 yp5Var) {
        this.a = yp5Var;
    }

    @Override // vca
    public final jv6 G0() {
        return null;
    }

    @Override // vca
    public final boolean h1(int i) {
        return true;
    }

    @Override // vca
    public final void l(int i) {
        yp5 yp5Var = this.a;
        zp5 zp5Var = yp5Var.x;
        if (i < 0 || i != yp5Var.n || yp5Var.h) {
            return;
        }
        int i2 = yp5Var.f - 1;
        boolean z = zp5Var.s1.getVisibility() == 0;
        yp5Var.f();
        if (yp5Var.f > i2) {
            zp5Var.F0(i2);
        }
        if (yp5Var.d.e() || !zp5Var.m1.Z0()) {
            return;
        }
        zp5Var.s1.e(false, z);
    }

    @Override // vca
    public final jv6 t0() {
        return this.a.x.X1;
    }

    @Override // vca
    public final void k1(ArrayList arrayList) {
    }
}
