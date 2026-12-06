// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class zh5 implements t2a {
    public final /* synthetic */ ai5 a;

    public zh5(ai5 ai5Var) {
        this.a = ai5Var;
    }

    @Override // t2a
    public final qm6 C0() {
        return this.a.x.U1;
    }

    @Override // t2a
    public final qm6 V0() {
        return null;
    }

    @Override // t2a
    public final void p(int i) {
        ai5 ai5Var = this.a;
        bi5 bi5Var = ai5Var.x;
        if (i < 0 || i != ai5Var.n || ai5Var.h) {
            return;
        }
        int i2 = ai5Var.f - 1;
        boolean z = bi5Var.p1.getVisibility() == 0;
        ai5Var.f();
        if (ai5Var.f > i2) {
            bi5Var.E0(i2);
        }
        if (ai5Var.d.e() || !bi5Var.j1.X0()) {
            return;
        }
        bi5Var.p1.e(false, z);
    }

    @Override // t2a
    public final boolean s1(int i) {
        return true;
    }

    @Override // t2a
    public final void W1(ArrayList arrayList) {
    }
}
