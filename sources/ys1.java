// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ys1 extends ye8 {
    public final /* synthetic */ y57 a;
    public final /* synthetic */ rp6 b;
    public final /* synthetic */ cv1 c;

    public ys1(cv1 cv1Var, y57 y57Var, rp6 rp6Var) {
        this.c = cv1Var;
        this.a = y57Var;
        this.b = rp6Var;
    }

    @Override // ye8, ef8
    public final void L(int i, fhc fhcVar, boolean z, int i2, int i3, boolean z2) {
        cv1 cv1Var = this.c;
        if (cv1Var.H5 != this.a) {
            return;
        }
        rp6 rp6Var = this.b;
        if (rp6Var.w || rp6Var.v || rp6Var.u || fhcVar != null) {
            cv1Var.F(rp6Var, fhcVar, z, i2, z2, 0L);
        } else {
            cv1Var.a0.w0();
        }
    }

    @Override // ye8, ef8
    public final ff8 M(y57 y57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.c7(this.a, null, i, z, true);
    }

    @Override // ye8, ef8
    public final boolean P() {
        cv1 cv1Var = this.c;
        if (cv1Var.a0 == null || !cv1Var.X7()) {
            return false;
        }
        cv1Var.a0.U();
        return true;
    }

    @Override // ye8, ef8
    public final y57 V() {
        y57 y57Var = this.c.H5;
        y57 y57Var2 = this.a;
        if (y57Var == y57Var2) {
            return y57Var2;
        }
        return null;
    }

    @Override // ye8, ef8
    public final void f(CharSequence charSequence) {
        this.c.a0.Q1(charSequence, false);
    }

    @Override // ye8, ef8
    public final boolean h() {
        return false;
    }
}
