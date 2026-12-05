// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class xt1 extends ij8 {
    public final /* synthetic */ e97 a;
    public final /* synthetic */ ws6 b;
    public final /* synthetic */ bw1 c;

    public xt1(bw1 bw1Var, e97 e97Var, ws6 ws6Var) {
        this.c = bw1Var;
        this.a = e97Var;
        this.b = ws6Var;
    }

    @Override // ij8, oj8
    public final void L(int i, emc emcVar, boolean z, int i2, int i3, boolean z2) {
        bw1 bw1Var = this.c;
        if (bw1Var.H5 != this.a) {
            return;
        }
        ws6 ws6Var = this.b;
        if (ws6Var.w || ws6Var.v || ws6Var.u || emcVar != null) {
            bw1Var.H(ws6Var, emcVar, z, i2, z2, 0L);
        } else {
            bw1Var.a0.v0();
        }
    }

    @Override // ij8, oj8
    public final pj8 M(e97 e97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.c7(this.a, null, i, z, true);
    }

    @Override // ij8, oj8
    public final boolean P() {
        bw1 bw1Var = this.c;
        if (bw1Var.a0 == null || !bw1Var.X7()) {
            return false;
        }
        bw1Var.a0.V();
        return true;
    }

    @Override // ij8, oj8
    public final e97 V() {
        e97 e97Var = this.c.H5;
        e97 e97Var2 = this.a;
        if (e97Var == e97Var2) {
            return e97Var2;
        }
        return null;
    }

    @Override // ij8, oj8
    public final void f(CharSequence charSequence) {
        this.c.a0.P1(charSequence, false);
    }

    @Override // ij8, oj8
    public final boolean h() {
        return false;
    }
}
