// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class yf2 implements ewb {
    public final /* synthetic */ eg2 a;

    public yf2(eg2 eg2Var) {
        this.a = eg2Var;
    }

    @Override // ewb
    public final void E(boolean z) {
        eg2 eg2Var = this.a;
        bw1 bw1Var = eg2Var.q1;
        eg2Var.C1 = !eg2Var.C1;
        if (eg2Var.B1 != null) {
            eg2Var.E1 = true;
            bw1Var.w7 = true;
            TLRPC.WallPaper wallPaper = eg2Var.E0() ? null : eg2Var.n1.g;
            h14 h14Var = eg2Var.B1.a;
            boolean z2 = h14Var.a;
            zv1 zv1Var = eg2Var.n1;
            if (z2) {
                zv1Var.q(null, wallPaper, z, Boolean.valueOf(eg2Var.C1), false);
            } else {
                zv1Var.q(h14Var, wallPaper, z, Boolean.valueOf(eg2Var.C1), false);
            }
            bw1Var.w7 = false;
        }
    }

    @Override // ewb
    public final boolean b() {
        return this.a.C1;
    }

    @Override // ewb
    public final boolean p() {
        return true;
    }
}
