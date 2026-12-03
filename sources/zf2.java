// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class zf2 implements ewb {
    public final /* synthetic */ fg2 a;

    public zf2(fg2 fg2Var) {
        this.a = fg2Var;
    }

    @Override // ewb
    public final void E(boolean z) {
        fg2 fg2Var = this.a;
        cw1 cw1Var = fg2Var.q1;
        fg2Var.C1 = !fg2Var.C1;
        if (fg2Var.B1 != null) {
            fg2Var.E1 = true;
            cw1Var.w7 = true;
            TLRPC.WallPaper wallPaper = fg2Var.E0() ? null : fg2Var.n1.g;
            i14 i14Var = fg2Var.B1.a;
            boolean z2 = i14Var.a;
            aw1 aw1Var = fg2Var.n1;
            if (z2) {
                aw1Var.q(null, wallPaper, z, Boolean.valueOf(fg2Var.C1), false);
            } else {
                aw1Var.q(i14Var, wallPaper, z, Boolean.valueOf(fg2Var.C1), false);
            }
            cw1Var.w7 = false;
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
