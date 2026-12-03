// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class yt1 extends bi8 {
    public final /* synthetic */ u87 a;
    public final /* synthetic */ ms6 b;
    public final /* synthetic */ cw1 c;

    public yt1(cw1 cw1Var, u87 u87Var, ms6 ms6Var) {
        this.c = cw1Var;
        this.a = u87Var;
        this.b = ms6Var;
    }

    @Override // bi8, hi8
    public final void L(int i, pkc pkcVar, boolean z, int i2, int i3, boolean z2) {
        cw1 cw1Var = this.c;
        if (cw1Var.H5 != this.a) {
            return;
        }
        ms6 ms6Var = this.b;
        if (ms6Var.w || ms6Var.v || ms6Var.u || pkcVar != null) {
            cw1Var.I(ms6Var, pkcVar, z, i2, z2, 0L);
        } else {
            cw1Var.a0.v0();
        }
    }

    @Override // bi8, hi8
    public final ii8 M(u87 u87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.c7(this.a, null, i, z, true);
    }

    @Override // bi8, hi8
    public final boolean P() {
        cw1 cw1Var = this.c;
        if (cw1Var.a0 == null || !cw1Var.X7()) {
            return false;
        }
        cw1Var.a0.V();
        return true;
    }

    @Override // bi8, hi8
    public final u87 V() {
        u87 u87Var = this.c.H5;
        u87 u87Var2 = this.a;
        if (u87Var == u87Var2) {
            return u87Var2;
        }
        return null;
    }

    @Override // bi8, hi8
    public final void f(CharSequence charSequence) {
        this.c.a0.P1(charSequence, false);
    }

    @Override // bi8, hi8
    public final boolean h() {
        return false;
    }
}
