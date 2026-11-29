// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class wt1 extends if8 {
    public final /* synthetic */ s67 a;
    public final /* synthetic */ lq6 b;
    public final /* synthetic */ zv1 c;

    public wt1(zv1 zv1Var, s67 s67Var, lq6 lq6Var) {
        this.c = zv1Var;
        this.a = s67Var;
        this.b = lq6Var;
    }

    @Override // if8, of8
    public final void L(int i, qhc qhcVar, boolean z, int i2, int i3, boolean z2) {
        zv1 zv1Var = this.c;
        if (zv1Var.H5 != this.a) {
            return;
        }
        lq6 lq6Var = this.b;
        if (lq6Var.w || lq6Var.v || lq6Var.u || qhcVar != null) {
            zv1Var.G(lq6Var, qhcVar, z, i2, z2, 0L);
        } else {
            zv1Var.a0.w0();
        }
    }

    @Override // if8, of8
    public final pf8 M(s67 s67Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.d7(this.a, null, i, z, true);
    }

    @Override // if8, of8
    public final boolean P() {
        zv1 zv1Var = this.c;
        if (zv1Var.a0 == null || !zv1Var.Y7()) {
            return false;
        }
        zv1Var.a0.U();
        return true;
    }

    @Override // if8, of8
    public final s67 V() {
        s67 s67Var = this.c.H5;
        s67 s67Var2 = this.a;
        if (s67Var == s67Var2) {
            return s67Var2;
        }
        return null;
    }

    @Override // if8, of8
    public final void f(CharSequence charSequence) {
        this.c.a0.S1(charSequence, false);
    }

    @Override // if8, of8
    public final boolean h() {
        return false;
    }
}
