// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class xt1 extends ai8 {
    public final /* synthetic */ s87 a;
    public final /* synthetic */ ks6 b;
    public final /* synthetic */ bw1 c;

    public xt1(bw1 bw1Var, s87 s87Var, ks6 ks6Var) {
        this.c = bw1Var;
        this.a = s87Var;
        this.b = ks6Var;
    }

    @Override // ai8, gi8
    public final void L(int i, okc okcVar, boolean z, int i2, int i3, boolean z2) {
        bw1 bw1Var = this.c;
        if (bw1Var.H5 != this.a) {
            return;
        }
        ks6 ks6Var = this.b;
        if (ks6Var.w || ks6Var.v || ks6Var.u || okcVar != null) {
            bw1Var.I(ks6Var, okcVar, z, i2, z2, 0L);
        } else {
            bw1Var.a0.w0();
        }
    }

    @Override // ai8, gi8
    public final hi8 M(s87 s87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.c7(this.a, null, i, z, true);
    }

    @Override // ai8, gi8
    public final boolean P() {
        bw1 bw1Var = this.c;
        if (bw1Var.a0 == null || !bw1Var.X7()) {
            return false;
        }
        bw1Var.a0.V();
        return true;
    }

    @Override // ai8, gi8
    public final s87 V() {
        s87 s87Var = this.c.H5;
        s87 s87Var2 = this.a;
        if (s87Var == s87Var2) {
            return s87Var2;
        }
        return null;
    }

    @Override // ai8, gi8
    public final void f(CharSequence charSequence) {
        this.c.a0.Q1(charSequence, false);
    }

    @Override // ai8, gi8
    public final boolean h() {
        return false;
    }
}
