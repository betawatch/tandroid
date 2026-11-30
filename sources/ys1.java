// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ys1 extends gg8 {
    public final /* synthetic */ a77 a;
    public final /* synthetic */ uq6 b;
    public final /* synthetic */ cv1 c;

    public ys1(cv1 cv1Var, a77 a77Var, uq6 uq6Var) {
        this.c = cv1Var;
        this.a = a77Var;
        this.b = uq6Var;
    }

    @Override // gg8, mg8
    public final void L(int i, nic nicVar, boolean z, int i2, int i3, boolean z2) {
        cv1 cv1Var = this.c;
        if (cv1Var.H5 != this.a) {
            return;
        }
        uq6 uq6Var = this.b;
        if (uq6Var.w || uq6Var.v || uq6Var.u || nicVar != null) {
            cv1Var.F(uq6Var, nicVar, z, i2, z2, 0L);
        } else {
            cv1Var.a0.w0();
        }
    }

    @Override // gg8, mg8
    public final ng8 M(a77 a77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.b7(this.a, null, i, z, true);
    }

    @Override // gg8, mg8
    public final boolean P() {
        cv1 cv1Var = this.c;
        if (cv1Var.a0 == null || !cv1Var.W7()) {
            return false;
        }
        cv1Var.a0.U();
        return true;
    }

    @Override // gg8, mg8
    public final a77 V() {
        a77 a77Var = this.c.H5;
        a77 a77Var2 = this.a;
        if (a77Var == a77Var2) {
            return a77Var2;
        }
        return null;
    }

    @Override // gg8, mg8
    public final void f(CharSequence charSequence) {
        this.c.a0.Q1(charSequence, false);
    }

    @Override // gg8, mg8
    public final boolean h() {
        return false;
    }
}
