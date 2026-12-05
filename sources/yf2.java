// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class yf2 implements uxb {
    public final /* synthetic */ eg2 a;

    public yf2(eg2 eg2Var) {
        this.a = eg2Var;
    }

    @Override // uxb
    public final void K(boolean z) {
        eg2 eg2Var = this.a;
        bw1 bw1Var = eg2Var.q1;
        eg2Var.C1 = !eg2Var.C1;
        if (eg2Var.B1 != null) {
            eg2Var.E1 = true;
            bw1Var.w7 = true;
            TLRPC.WallPaper wallPaper = eg2Var.E0() ? null : eg2Var.n1.g;
            i14 i14Var = eg2Var.B1.a;
            boolean z2 = i14Var.a;
            zv1 zv1Var = eg2Var.n1;
            if (z2) {
                zv1Var.q(null, wallPaper, z, Boolean.valueOf(eg2Var.C1), false);
            } else {
                zv1Var.q(i14Var, wallPaper, z, Boolean.valueOf(eg2Var.C1), false);
            }
            bw1Var.w7 = false;
        }
    }

    @Override // uxb
    public final boolean b() {
        return this.a.C1;
    }

    @Override // uxb
    public final boolean z() {
        return true;
    }
}
